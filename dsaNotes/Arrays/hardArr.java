package dsaNotes.Arrays;
import java.util.*;

//pascals triangle
/*

            1
          1   1
        1   2   1
      1   3   3   1
    1   4   6   4   1
  1   5  10  10   5   1
1   6  15  20  15   6   1

it is of the form this now 3 questions can be asked:
row x, col y pee konsa element h
nth row print krke dedo
ya fir pura pascals triangle till nth row dedo

1-> best tarika ye hota h yrr formula hota h iska ki nth row and rth col pe number hmesha (n-1)C(r-1) hota h = n!/((r!)*(n-r)!)
    so think like patterns do u need to do this? turns out this can be simplified as for eg 10C3=> 10*9*8/3*2*1
    so func(n,r) mein loop from i=0 to 3 -> res=res*(n-i); res=res/(i+1); isse simplify hojaegaa
    tc:0(r)

2-> to calculate whole row: 
    
    vahi approach bhai for (col=1 to n){
            print(nCr(n-1,c-1));
    } -----> isse iski tc: 0(n*r) karib

    how to better it?
    think of pattern every element for eg if u take 5th row: 1,5,10,10,5,1 to for every thing
    first me to aaya 1, second me hoga 1*(5)/1 .........5*(4)/2........prevAns*(3)/3 pattern numerator bdh rha h and denominator ghat rha h
    thats our approach to simplify it to 0(n) tc:
    
    ans=1;
    print(ans);
    for(i=1 to n){
      ans=ans*(n-i);
      ans=ans/i;
      print(ans);
    }


3 -> to print whole pascal triangle brute force u can think of is ki for (row=1 to n) nested me make temp list col=(1 to row)---> print nCr(row-1,col-1): isko temp list me dalo and then add krdo temp list ko ans mee after every col loop
    tc:  0(n*n*r) --> n^3 ke around

    to make it better?
    vahi purane vala approach ki 0(n) me row generate krdega and 0(n) for all rows toh total tc: 0(n^2) hojaegii good approach

 */

class Pascals {

    public List<Integer> generateRow(int row){
        List<Integer> temp=new ArrayList<>();
        temp.add(1);
        int ans=1;

        for(int i=1;i<row;i++){
            ans*=row-i;
            ans/=i;
            temp.add(ans);
        }

        return temp;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=1;i<=numRows;i++){
            List<Integer> temp=new ArrayList<>();
            temp=generateRow(i);
            ans.add(temp);
        }
        return ans;
        
    }
}


//majority element >n/3
/*
arr di hogi: [1,1,1,3,3,2,2,2] vo vo element dede jo n/3 se zyada are h here [1,2] ans

solun: at max ans will have 2 answers

so brute force: vahi bkc simple hrr ek element prr jao and check kroww kitni freq h
            new list array [2] size ki
            for (i=0 to n):
               if(list.size==0 || list[0]!=arr[i]):
                  count=0;
                  for(j=0 to n):
                     if(arr[j]==arr[i]){count++;}
                  if(count>n/3)--> list.add(arr[i])
                  if list.size==2--> break
            return list;

    so isme tc: 0(n^2) and sc:0(1)
    
better: vahi hashing ka tarika but a good variation isme bjae pehele traverse krke hashmap me store krow and then tum hashmap p traverse kroww keep a check
        if freq uski >n/3 hojati h means ans me add hoga hi so simple add krdoww
        tc:0(n) and sc:0(n) for hashmap so better kse krr sktee ho?

optimal: vahi h yrr moores voting algo but just with little checks so that dikkt na rhee
         hmne vahi logic liya h cancellation vala and if number element 1 ya element 2 ke braabrr h toh add hoga and if ni h toh dono me se -- hoga means different element cuts their domination
         and thats how we do and just check if aage tum new element1 ya element 2 lete ho toh check krlena ki vo element alternate element me na hoee

         and at the end just do a manual check ki vo element h bhi ya niii

         tc:0(2n) lgegi isme 0(n) for checking as well islie
*/

class MooresOptimised {
    public List<Integer> majorityElement(int[] nums) {
        int el1=0,el2=0;
        int cnt1=0,cnt2=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(cnt1==0 && nums[i]!=el2){
                el1=nums[i];
                cnt1=1;
            }
            else if(cnt2==0 && nums[i]!=el1){
                el2=nums[i];
                cnt2=1;
            }
            else if(nums[i]==el1){cnt1++;}
            else if(nums[i]==el2){cnt2++;}
            else{
                cnt1--;
                cnt2--;
            }
        }

        List<Integer> ans=new ArrayList<>();
        cnt1=0;
        cnt2=0;

        for(int i=0;i<n;i++){
            if(nums[i]==el1){cnt1++;}
            else if(nums[i]==el2){cnt2++;}
        }
        
        int mm=(n/3)+1;
        if(cnt1>=mm){ans.add(el1);}
        if(cnt2>=mm){ans.add(el2);}

        return ans;


        
    }
}