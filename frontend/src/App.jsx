import { useEffect, useState } from 'react';

const API = 'http://localhost:8080/api/urls';
export default function App() {
  const [url, setUrl] = useState('');
  const [expiry, setExpiry] = useState('');
  const [links, setLinks] = useState([]);
  const [created, setCreated] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  async function loadLinks() {
    try { const response = await fetch(API); if (response.ok) setLinks(await response.json()); }
    catch { setError('Cannot connect to the API. Make sure the backend is running.'); }
  }
  useEffect(() => { loadLinks(); }, []);
  async function submit(event) {
    event.preventDefault(); setError(''); setCreated(null); setLoading(true);
    try {
      const response = await fetch(API, { method: 'POST', headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ url, expiresInHours: expiry ? Number(expiry) : null }) });
      const data = await response.json();
      if (!response.ok) throw new Error(data.message || Object.values(data).join(', ') || 'Could not shorten URL');
      setCreated(data); setUrl(''); setExpiry(''); await loadLinks();
    } catch (e) { setError(e.message); }
    finally { setLoading(false); }
  }
  async function copy(value) { try { await navigator.clipboard.writeText(value); } catch { setError('Clipboard access was blocked by the browser.'); } }
  return <main className="shell">
    <header><div className="brand"><span className="brand-mark">↗</span> linkly</div><span className="tag">SIMPLE LINK MANAGEMENT</span></header>
    <section className="hero"><p className="eyebrow">MAKE EVERY LINK COUNT</p><h1>Short links.<br/><em>Big possibilities.</em></h1>
      <p className="sub">Turn long, messy URLs into clean links that are easy to share and manage.</p></section>
    <section className="panel">
      <form onSubmit={submit}>
        <label htmlFor="url">Paste your long URL</label>
        <div className="url-input"><span>↗</span><input id="url" type="url" placeholder="https://example.com/your/very/long/link" value={url} onChange={e => setUrl(e.target.value)} required /></div>
        <div className="form-bottom"><div><label htmlFor="expiry">Link expires (optional)</label><select id="expiry" value={expiry} onChange={e => setExpiry(e.target.value)}><option value="">Never</option><option value="24">After 24 hours</option><option value="168">After 7 days</option><option value="720">After 30 days</option></select></div>
        <button disabled={loading}>{loading ? 'Creating…' : 'Shorten URL →'}</button></div>
      </form>
      {error && <p className="error">{error}</p>}
      {created && <div className="created"><div><small>YOUR SHORT LINK IS READY</small><a href={created.shortUrl} target="_blank" rel="noreferrer">{created.shortUrl}</a></div><button className="copy" onClick={() => copy(created.shortUrl)}>Copy link</button></div>}
    </section>
    <section className="links-section"><div className="section-heading"><div><p className="eyebrow">YOUR WORKSPACE</p><h2>Recent links</h2></div><span className="count">{links.length} LINKS</span></div>
      {links.length === 0 ? <div className="empty">Your shortened links will appear here.</div> : <div className="table-wrap"><table><thead><tr><th>SHORT LINK</th><th>DESTINATION</th><th>CLICKS</th><th>CREATED</th></tr></thead><tbody>{links.map(item => <tr key={item.shortCode}><td><a href={item.shortUrl} target="_blank" rel="noreferrer">{item.shortCode}</a></td><td className="destination" title={item.originalUrl}>{item.originalUrl}</td><td>{item.clickCount}</td><td>{new Date(item.createdAt).toLocaleDateString()}</td></tr>)}</tbody></table></div>}
    </section>
    <footer>LINKLY <span>•</span> A SIMPLE URL SHORTENER PROJECT</footer>
  </main>;
}
