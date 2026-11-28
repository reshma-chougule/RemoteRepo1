package ClassPractice;

public class SeparateNumberNString {

	public static void main(String[] args) {
		//eliminate duplicates and separate number and string
        String s="aasss3jJtT6789";
        String[] strarr=s.split("");
        String s1="";
        for(int i=0;i<=strarr.length-1;i++)
        {
            if(!s1.contains(strarr[i]))
            {
                s1=s1+s.charAt(i);
            }
        }
        System.out.println(s1);
        String str="";
        String num="";
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)>='a' && s1.charAt(i)<='z')
            {
                str=str+s1.charAt(i);
            }
            else if(s1.charAt(i)>='A' && s1.charAt(i)<='Z')
            {
                str=str+s1.charAt(i);
            }
            else
            {
                num=num+s1.charAt(i);
            }
        }
        System.out.println(str);
        System.out.println(num);
    }

}
