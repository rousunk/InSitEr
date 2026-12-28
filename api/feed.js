// Server-side Blogspot feed proxy: browser JSONP/CORS can be blocked on
// phones, so the website fetches same-origin /api/feed instead.
module.exports = async (req, res) => {
  const start = Math.max(1, parseInt(req.query.start || '1', 10) || 1);
  const url = 'https://insiterapp.blogspot.com/feeds/posts/default?alt=json&start-index=' + start + '&max-results=6';
  try {
    const r = await fetch(url);
    if (!r.ok) throw new Error('feed ' + r.status);
    const data = await r.json();
    res.setHeader('Cache-Control', 's-maxage=300, stale-while-revalidate=600');
    res.status(200).json(data);
  } catch (e) {
    res.status(502).json({ error: 'feed unavailable' });
  }
};
