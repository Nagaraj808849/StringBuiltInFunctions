public class ProblemsOnBuiltInFunctions {
    public static void separateNameAndDomainInGmail()
    {

        String str="nagaraj@gmail.com";
        int index=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i) == '@')
            {
                index=i;
                break;   
            }
        }
        System.out.println(str.substring(0,index));
        System.out.println(str.substring(index+1,str.length()));
    }
    public static void checkIsBinary()
    {
        String str="010101101010110";
        System.out.println(str.matches("[0-1]+"));
    }

    public static void checkIsHexadecimal()
    {
        String str="01547685ABDF";
        System.out.println(str.matches("[0-9A-F]+"));
    }

    public static void ValidateDate()
    {
       // String str="43/03/2005";
       // String str="33/19/2005";
        String str="01/08/2005";
        System.out.println(str.matches("[0-3][0-9]/[0-1][0-9]/[0-9]{4}"));
    }
    public static void main(String[] args) {
        separateNameAndDomainInGmail();
        checkIsBinary();
        checkIsHexadecimal();
        ValidateDate();
    }
}
