document.querySelector('#paste').addEventListener('click', async () => {
  try { document.querySelector('#url').value = await navigator.clipboard.readText(); }
  catch { document.querySelector('#url').focus(); }
});
document.querySelectorAll('.copy').forEach(button => button.addEventListener('click', async () => {
  try {
    await navigator.clipboard.writeText(button.dataset.url);
    const previous = button.textContent;
    button.textContent = 'Copied';
    setTimeout(() => button.textContent = previous, 1500);
  } catch { window.prompt('Copy this link', button.dataset.url); }
}));
document.querySelector('#filter').addEventListener('input', event => {
  const term = event.target.value.toLowerCase();
  document.querySelectorAll('.link-item').forEach(item => {
    item.hidden = !item.textContent.toLowerCase().includes(term);
    item.style.display = item.hidden ? 'none' : '';
  });
});
