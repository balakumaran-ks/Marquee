//leetcode 394

let string = "2[ab3[c2[d]]]ef";
let stack = [];
let nums = "0123456789";

for (let i = 0; i < string.length; i++) {
  let ch = string.charAt(i);
  if (ch != "]") {
    stack.push(ch);
  } else {
    let temp = "";
    while (stack[stack.length - 1] != "[") {
      temp = stack.pop() + temp;
    }
    stack.pop(); //to remove [
    let num = "";
    while (nums.includes(stack[stack.length - 1])) {
      num = stack.pop() + num;
    }
    num = parseInt(num);
    stack.push(temp.repeat(num));
  }
}

let res = "";
while (stack.length != 0) {
  res += stack.shift();
}

console.log(res);
