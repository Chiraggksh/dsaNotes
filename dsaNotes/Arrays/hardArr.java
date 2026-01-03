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
