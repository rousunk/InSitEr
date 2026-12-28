// Server-side Blogspot feed proxy: browser JSONP/CORS can be blocked on
// phones, so the website fetches same-origin /api/feed instead.
module.exports = async (req, res) => {
  const start = Math.max(1, parseInt(req.query.start || '1', 10) || 1);
  const url = 'https://insiterapp.blogspot.com/feeds/posts/default?alt=json&start-index=' + start + '&max-results=6';
  try {
    const r = await fetch(url);
    if (!r.ok) throw new Error('feed ' + r.status);
    const data = await r.json();
    // Terms / Privacy / About posts live in Settings/About, not in Feed.
    const isPolicy = (e) => {
      const link = (e.link || []).find((l) => l.rel === 'alternate');
      const u = ((link && link.href) || '').toLowerCase();
      const t = (((e.title || {}).$t) || '').toLowerCase().replace(/[^a-z]+/g, ' ').trim();
      return /terms-and-conditions|privacy-policy|about-insiter/.test(u) ||
        t === 'terms and conditions' || t === 'privacy policy' ||
        t === 'about insiter' || t.startsWith('about insiter ');
    };
    if (data.feed && Array.isArray(data.feed.entry)) {
      data.feed.entry = data.feed.entry.filter((e) => !isPolicy(e));
    }
    res.setHeader('Cache-Control', 's-maxage=300, stale-while-revalidate=600');
    res.status(200).json(data);
  } catch (e) {
    res.status(502).json({ error: 'feed unavailable' });
  }
};
