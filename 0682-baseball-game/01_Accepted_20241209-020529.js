/**
 * @param {string[]} operations
 * @return {number}
 */
function isDigit(ch) {
  return ch !== "C" && ch !== "D" && ch !== "+";
}

const isEmpty = (stack) => {
  return stack.length === 0;
};

var calPoints = function (operations) {
  let stack = [];
  for (let i = 0; i < operations.length; i++) {
    if (isDigit(operations[i])) {
      stack.push(+operations[i]);
    } else {
      switch (operations[i]) {
        case "C":
          stack.pop();
          break;
        case "D":
          let s = stack.pop();
          stack.push(s);
          stack.push(s * 2);
          break;
        case "+":
          let a = stack.pop();
          let b = stack.pop();
          console.log(a);
          console.log(b);
          stack.push(b);
          stack.push(a);
          stack.push(a + b);
          break;
        default:
          break;
      }
    }
  }
  let res = 0;
  while (!isEmpty(stack)) {
    res += stack.pop();
  }
  return res;
};