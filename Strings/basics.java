package dsaNotes.Strings;

/* STRINGS BASICS INITIALISATION 

strings are sequence of characters- when multiple characters combine
jse char ch='a' toh isme char jo h vo datatypeee h

strings kse bnate h ?

1) String s="Chirag" so isme String is non primitive datatype (class), s is object and "" me literal h

2) phla method literal and second method is new keyword: String s= new String ("Chirag")

dono me kaafi difference hote h

2 memory hoti h stack memory and heap memory: ab heap memory me ek area hota h string pool toh jse
if String a="chirag";
String b="chirag" toh yee dono same chirag ko point krri hoti h java me 

values to chalo heap memory me stored but stack memory me store hote h hmaree variables
but new keyword se it forces to create a different object in heap memory rather than just pointing

toh first vale me a==b true hoga but second vale me a==b false hogaa
so first is memory efficient, faster, recommended, 

to compare string u can do a==b but isme ye reference check krta h rather than this i can use a.equals(b) to check the content

3) char array se bhi bnaskte h string when we have to work on different characters differently: 
char arr[] = {'H', 'e', 'l', 'l', 'o'};
String s = new String(arr);

now ek or tarika hota h string bnane kaa that is StringBuilder:
StringBuilder sb = new StringBuilder();
sb.append("Hello");
String s = sb.toString();

ADVANCED CONCEPT:
ek cheez agar manle i have made new keyword se string or m reference ka use krna chahta hu taki new na bne toh i can use intern keyword

String s1 = new String("Hello");
String s2 = s1.intern();
String s3 = "Hello";

System.out.println(s2 == s3); // true

 */

/* STRING IS IMMUTABLE

string is immutable: u cant change it:
eg: String str="Chirag"; agar m str.setCharAt(4)='v' niiiii hoogaa ye gltt ajaegaa bhaijiii

hann agar m uski value new krdu str="kaushik" toh vo to hojaegaaa

lets understand clear difference:
asal me yee hua string pool me new kaushik bnaa and tere str ka reference change huaa, real string change ni hui so its still immutable

what is StringBuilder then?
as we know strings are immutable, to unka content change ni hoskta right?

if i do :
String s = "Hello";
s = s + " World";

i think ki s change hua but noi, uski value alg bnii and it now points to a new object so every modification creates a new string

toh main problem yehi thii ki bhaiii strings immutable h orr agar thodi si bhi modifications kruga to new string bnegi
String s = "";

for(int i=0; i<100000; i++){
    s = s + i;
}
memory waste, time waste and bht slow hojaegaaa
immutability bhi zruri tha kyuki security, string pool

hence string builder came which is mutable sequence of characters:
content can change, and same object modified repeatedly

StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");

System.out.println(sb); //Hello World

internally: uses char array, when u append same array me characters add hote h,if full new bigger array created: its default capacity is around 16
            jse hi fill hua new capacity me hotaa h newCapacity = oldCapacity * 2 + 2

functions:
sb.append();
sb.deleteCharAt(2);
sb.reverse();
sb.setCharAt(0,'a');
sb.toString() -> converts to a normal string which is mutable 

 

 */

/* COMPARE STRINGS:

1) a==b ---> checks the reference ki same refer krra h yaa nii
2) a.equals(b) ---> checks actual content but it is case sensitive 
3) a.equalsIgnoreCase(b) --> ignores case sensitivity
 */

/* String input

same scanner and sc.next() and sc.nextLine() .....next vala gap aate hi rukjata h so ek word leta h bss
so next() rkhta tony
but nextLine() lega full line
 */

/* common string methods

s.length()
compare string lexographically -> s.compareTo(s1) return in positive or negative value
s.charAt(i)
to get first index of a word: s.indexOf("cat")
to get last index : s.lastIndexOf('a')
to check if character is digit or not Character.isDigit(ch)
to convert integer to string ; either valueOf or Integer.toString(123)
to convert integer from string: Integer.parseInt(s);
to get ascii value of character: int ascii= (int)'A';
to remove all vowels : s.replaceAll("[aeiouAEIOU]", "")
to split with multiple spaces: s.split("\\s+")
if array given and i need to join: String.join(" ", words);
to sort characters: s.toCharArray() and then Arrays.sort(arr);
s.equals(s2)
s.equalsIgnoreCase(s3)

s.isEmpty() --> checks ki length 0 h yaa ni
s.isBlank() --> checks length 0 ya sirf spaces
s.trim() --> remove the left and right spaces but ye return krta h toh variable me change krdena s=s.trim() aisee
s.toUpperCase()
s.toLowerCase()

s.substring(i,j) --> part of string nikaalna contiguous begin se ending-1 tk chlta h 
s.contains("Love") --> returns true or false

s.valueOf(num) -> yeee naa string ke andr if integer hoga toh usko "" string me convert krdegaaa
for eg: int num=123
        num=num+1 ---> 123 hoga
        but if String s=s.valueOf(num)
        then s=s+1 hoga 1231

s.startsWith(prefix)
s.endsWith(suffix) dono true false check krta h and start and end contiguous characters

s.toCharArray() --> string ko character array me convert krdetaa h --> char arr[]=s.toCharArray();

s.split() --> s.split(",") kisi delimiter ke aadhar pe multiple word string ka array return krdegaa

eg: Chirag
s.replace(i,k) --> Chkrag ye dedga anss

if character is given and i have to convert it into string:
Character.getNumericValue(ch);
yaa fir Integer.parseInt(String.valueOf(ch));
or ascii value ch-'0'; --> ascii range A-Z hote h 65-90 and a-z hote h 97-122
 

 
 */

/* practice questions:

reverse a string:
bhaii kchniii h ek to swap 2 ptr approach lgaskte orr bht lullu approach jo gdhi approach h ki normal-> new string me last se 0 tk traverse krloww

palindrome check:
ya to new string lo use reverse kralo and then check if ch1==ch2 vrna false;

public static boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while(left < right){

            if(s.charAt(left) != s.charAt(right)){
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
        this or loop from 0 to n/2 beshht 
 */