// Use only with the reviewed script.js revision linked in README.md.
const {readFileSync} = require("node:fs");
const assert = require("node:assert/strict");
const code = readFileSync(process.argv[2], "utf8");
const start = code.indexOf('battleCard.addEventListener("pointerdown"');
const end = code.indexOf('\n});', start);
assert(start >= 0 && end > start, "Handler changed. Review before retesting.");
const handler = code.slice(start, end + 4);
let listener, attacks = 0;
const card = {addEventListener(name, callback) {
  assert.equal(name, "pointerdown");
  listener = callback;
}};
new Function("battleCard", "attackMonster", "getAttackPower", "showPlusText", handler)(
  card, () => attacks++, () => 1, () => {}
);
for (const [name, tagName, stageSelector, expected] of [
  ["battle area", "DIV", false, 1],
  ["button", "BUTTON", false, 0],
  ["stage child", "SPAN", true, 0],
]) {
  attacks = 0;
  listener({target: {tagName, closest: selector =>
    selector === ".stage-select-bottom" && stageSelector ? {} : null}});
  assert.equal(attacks, expected, name);
  console.log("PASS", name);
}
