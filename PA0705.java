//1.1 Explain the difference between the double equals operator (==) and the single equals operator (=) in JavaScript.

== (double equals) is a comparison operator. It checks whether two values are equal and returns either true or false.
= (single equals) is an assignment operator. It assigns a value to a variable.

Example:
let apples = 6;
let bananas = 7;
console.log(apples == bananas); // false
apples = bananas;               // apples is now 7

//1.2 If apples = 6 and bananas = 7, what boolean value does apples == bananas produce? 

let apples = 6;
let bananas = 7;

console.log(apples == bananas);

//1.3 What happens if you write if (apples = bananas) instead of if (apples == bananas)? Describe the bug and the final value of apples

//If I write if (apples = bananas), JavaScript assigns the value of bananas to apples instead of comparing them. Since bananas is 7, apples also becomes 7. Because 7 is a non-zero value, the condition is treated as true, so the code inside the if statement runs. This is a bug because I accidentally changed the value of apples instead of checking if the two values were equal.//

//1.4 Write JavaScript code that declares apples = 6 and bananas = 7, uses if (apples == bananas) correctly, then demonstrates the assignment bug with if (apples = bananas) and uses console.log(apples) to show the result.

let apples = 6;
let bananas = 7;

// Correct comparison
if (apples == bananas) {
    console.log("They are equal.");
} else {
    console.log("They are not equal.");
}

// Assignment bug
if (apples = bananas) {
    console.log("This statement runs.");
}

console.log(apples);

//1.5 Write JavaScript code for a while loop that keeps prompting "Enter a character:" while user input is equal to '#', then logs "Process completed" when any other character is entered

let character = prompt("Enter a character:");

while (character == "#") {
    character = prompt("Enter a character:");
}

console.log("Process completed");

//1.6 Provide the corrected if statement using == (or ===) and explain why apples is no longer changed

if (apples == bananas) {
    console.log("The values are equal.");
}