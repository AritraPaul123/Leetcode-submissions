/**
 * @param {number} num
 * @return {number}
 */
var findComplement = function (num) {
  if (num === 0) {
    return 1;
  }
  let q = num;
  let sum = 0;
  let arr = [];
  while (q != 0) {
    arr.push(q % 2);
    q = Math.floor(q / 2);
  }
  for (let i = 0; i < arr.length; i++) {
    if (arr[i] === 0) {
      arr[i] = 1;
    } else {
      arr[i] = 0;
    }
  }
  for (let i = 0; i < arr.length; i++) {
    sum += 2 ** i * arr[i];
  }
  return sum;
};
