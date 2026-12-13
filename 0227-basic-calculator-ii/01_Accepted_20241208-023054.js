/**
 * @param {string} s
 * @return {number}
 */
let isOperator = (char) => {
  return char === "+" || char === "-" || char === "*" || char === "/";
};

let isEmpty = (arr) => {
  return arr.length === 0;
};

var calculate = function (s) {
  if (s === "" || s.length === 0) {
    return 0;
  }
  let num = "";
  let stack = [];
  let op = "+";
  let res = 0;
  for (let i = 0; i < s.length; i++) {
    if (!isOperator(s[i])) {
      num += s[i];
    }
    if ((isOperator(s[i]) && s[i] !== " ") || i === s.length - 1) {
      switch (op) {
        case "+":
          if (num === "") {
            stack.push(0);
          } else {
            stack.push(Number(num));
          }
          break;
        case "-":
          stack.push(Number(num) * -1);
          break;
        case "*":
          stack.push(Math.trunc(stack.pop() * Number(num)));
          break;
        case "/":
          stack.push(Math.trunc(stack.pop() / Number(num)));
          break;
        default:
          break;
      }
      op = s[i];
      num = "";
    }
  }
  while (!isEmpty(stack)) {
    res += stack.pop();
  }
  return res;
};
