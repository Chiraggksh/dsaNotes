
/* lecture 1

top k from sorted structures: array, list, 2d etc

 ek scenario deta hu bhaii suppose 2 array arr1=9,5,7 and arr2=8,1,6 i give u a task ki top k sum pair vale jo nikalskte h unka pair btaoooooo
 jse top 4 pair sum would be: 9,8...9,6...7,8....5,8 aisaa kchhh

 now normal approach kya hogi brute: generate all pair sum and then apna sort krr and then find the top k aisa kch heina...but my question iss isse to n^2 chli jaegii only bcz of generating all pair sum
 what if we sort the numbers? tb bhi koi dikkt ni kyukiii hme to bss pairs chahieee sorted se ye hoga sum bhi ek particular order follow krega

 is ordering se bcch skte h humm and notice kregaa ki sort krke sum lega to sum bhi sorted fashion me aega...
 9,8..9,6...9,1 --> 17,15,10
 and similar 15,13,8 and third 13,11,6 and then you can apply your logic

 if min sum chahiee hota to ascending order me krdetaa paaji thats itt

 toh basically ye pattern tb useful h jb tjhse top k, smallest k, largest k poocha hoo to heap hmesha mn me ana chahiee 

 how heap helps? tjhe isme sare pairs ni nikaalne
 
 eg: 1,7,11
     2,4,6 

     ab dkh normally kya krtaa hu yee krta naa sbhi pairs nikaalta fir sort krta and then sum nikaalta...hmne best dkhaa
     top k chahie to sort krliaa (min 3 sum chahiee question me dia h)
     so first we know min sum dono array ke min se milega so priority queue me dalde min heap : 3,0,0 (sum,idx,idx)
     now niklega and result me store (1,2) and teraa ab dilemnaa ye h ki min sum orr konsa hoskta h yaa to i+1,j orrr i,j+1 hoskta h heinaa
     to ek kaam kroww dono ko krloo and min heap me daldoo....and jse jse minheap se nikalta rhegaa vse vse result me store krtee jaoo and dheere dheere apka kaam bntaa jaegaa bhaiiji

sorted kch bhi hoskta h ki linked list, stream, array, 2d yaa kch bhii and then mergee yaa kch krna ho
manlo array me possible subarray me jo max number h vo nikaalo and top ke 3 hence sare possibility se better kse krowww


problem pattern:
-> top k, best k, kth smallest, kth largest
-> merge k sorted list/ arrays
-> sorted rows in 2d matrix find top k
-> sorted columns in 2d matrix find top k
-> pair sums find top k
-> sub array sums find top k 

aisa kchhh
check: avoiding all possibility, can heap help, you only care about next best thats it not all
  
 */