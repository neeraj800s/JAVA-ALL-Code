package Recursion;
//moves all x to the end of the String
public class Recursion9 {

    public static void moveALLX(String str,int index,int count,String newString){
        if(index==str.length()){
            for(int i=0;i<count;i++){
                newString+='x';
            }
            System.out.println(newString);
            return;
        }
        char currChar = str.charAt(index);
        if(currChar=='x'){
            count++;
            moveALLX(str, index+1, count, newString);
        }else{
            newString = newString+currChar;
            moveALLX(str, index+1, count, newString);
        }


    }

    public static void main(String[] args) {
        String str = "axbxcxdx";
        moveALLX(str, 0, 0, " ");
    }
}
