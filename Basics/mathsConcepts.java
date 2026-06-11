package dsaNotes.Basics;

/* binary exponentiation / fast exponentiation what is this?

efficient way to calculate big powers jse a^b vse bht time lgta but now u can do this in 0(logb) tc

2^100 krna hota to 100 times multiply krta so 0(b)

maths property krdoo.....a^b hojaegaa (a^b/2)*2; ye to hua if even otherwise u can use odd

pseudo code:
f(a,b): int half=findpow(a,b/2) nikaalo then half*half and then if even toh return ans else a se multiplyy
base case if b==0 return 1 thats itt
hence log(b) with base 2

this is recursive so iterative b hoskta h
extra knowledge: numbers k sath modulo krlena and then modulo krlena jaha jaha multiplyy krdoww
 */
