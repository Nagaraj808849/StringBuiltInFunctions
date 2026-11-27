class BuiltInFunction1 {
    public static void Demo(){
        String str = "Nagaraj";
        System.out.println(str);
       char[] ch= str.toCharArray();
       for(int c:ch)
       {
        System.out.println((char)c);
       }
    }

    public static void DemoEquals(){
        String str1 = "Nagaraj";
        String str2 = "ramesh";
        String str3 = "Nagaraj";
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
    }

     public static void DemoEqualsIgnoreCase(){
        String str1 = "Nagaraj";
        String str2 = "Nagaraj";
        String str3 = "nagAraj";
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.equalsIgnoreCase(str3));
    }
     // compareto- compare to lexicographically
     //return 0 if string is equal
     //compare based on the unicode values
     //syntax str1.compare(str2)
    public static void compareStrings()
    {
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "Appl";
        String str4 = "Apple";

        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo(str3));
        System.out.println(str1.compareTo(str4));
    }
    // compare to ignore case sensitive
    public static void compareStringsIgnoreCasesensitive()
    {
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "appl";
        String str4 = "Apple";

        System.out.println(str1.compareToIgnoreCase(str2));
        System.out.println(str1.compareToIgnoreCase(str3));
        System.out.println(str1.compareToIgnoreCase(str4));
    }
     //contains
    public static void  IfStringContains(String sentence)
    {
        System.out.println(sentence.contains("java"));
        System.out.println(sentence.contains("php"));
    }
    //trim() --remove theleading spaces and realising spaces
    //used:user input,file reading,database values
     public static void  Trim(String sentence)
    {
        System.out.println(sentence.trim());
       
    }
    //spilt-- breaks string into pieces
    //return type :StringArray
    //used:csv files,sentences split,names split,tokenization
     public static void  Split(String sentence)
    {
       String words[]=sentence.split("");

        for(String word : words ) //result is array we need a loop to print
        {
          System.out.println(word);
        }
    }
    //subString(begin index --return character from begin index to till end)
     public static void  SubString()
    {
        String sentence = "javaProgramming";
        System.out.println(sentence.substring(3));
        
    }
       //subString(begin index --return character from begin index to till end index)
    public static void  SubStringB2E()
    {
        String sentence = "javaProgramming";
        System.out.println(sentence.substring(3,8));   
    }
    
    //indexOf() -- return first occurance if found if not then returns -1
    //used:validation ,searching
     public static void  IndexOf()
    {
        String sentence = "javaProgramming";
        System.out.println(sentence.indexOf("P"));   
    }
    public static void lastIndexOf()
    {
        
        String sentence = "javaProgramming";
        System.out.println(sentence.lastIndexOf("a"));
    }

    //other indexOf methods h w
    // lastindexOf

    //valueOf()-- converts primitive data into string
    //overload method
    //primitive datatype
    //concatination , display, file writing
     public static void  ValueOf()
    {
        int num=100;
       String str= String.valueOf(num);
       System.out.println(str);  
    }
     
    //matches()-- :regular expression
    //dot  --  everything except newline only single character
    //dot contains - letters,spcl char,numbers etc
    static void matches()
    {
        //String str="a";
        String str="abhgbh";
        System.out.println(str.matches("."));
    }
    //matches the one digit
    public static void CheckDigit()
    {
       // String str="6";//true
       String str="A";//false

        System.out.println(str.matches("\\d"));

    }

    //\w -- matches one word
    //Equals to a-z A-Z 0-9
     public static void CheckWord()
    {
        System.out.println("A".matches("\\w"));//true
        System.out.println("9".matches("\\w"));//true
        System.out.println("@".matches("\\w"));//false
        System.out.println("_".matches("\\w"));//true
        System.out.println(" ".matches("\\w"));//false
    }
    //chech non digit
    public static void CheckNonDigit()
    {
        System.out.println("A".matches("\\D"));//true
        System.out.println("9".matches("\\D"));//false
        System.out.println(" ".matches("\\D"));//true        
    }
    // \s-- matches one white spaces
     public static void CheckSpaces()
    {
        System.out.println(" ".matches("\\s"));//true
        System.out.println("A".matches("\\s"));//false
        System.out.println("5".matches("\\s"));//false       
    }
     public static void CheckNonSpaces()
    {
        System.out.println(" ".matches("\\S"));//true
        System.out.println("f".matches("\\S"));//false
        System.out.println("5".matches("\\S"));//false       
    }
     public static void CheckNonWord()
    {
        System.out.println("4".matches("\\W"));//false
        System.out.println("A".matches("\\W"));//false
        System.out.println("@".matches("\\W"));//true   
    }
    //Quentifiers
    //Star operator
     public static void StarQuentifiers()
    {
       String str1="abababababccc";
       String str2="";
       String str3="fgggg";
       System.out.println(str1.matches("[abc]*"));
       System.out.println(str2.matches("[abc]*"));
       System.out.println(str3.matches("[abc]*"));

    }
    public static void PlusQuentifiers()
    {
       String str1="abababababccc";
       String str2="";
       String str3="abababab";
       System.out.println(str1.matches("[abc]+"));
       System.out.println(str2.matches("[abc]+"));
       System.out.println(str3.matches("[abc]+"));

    }

    public static void ExactCountQuentifiers()
    {
       String str1="abc";
       String str2="";
       String str3="aba";
       System.out.println(str1.matches("[abc]{3}"));
       System.out.println(str2.matches("[abc]{3}"));
       System.out.println(str3.matches("[abc]{3}"));

    }
    public static void minAndMaxQuentifiers()
    {
       String str1="abababababccc";
       String str2="ab";
       String str3="ababab";
       System.out.println(str1.matches("[abc]{3,7}"));
       System.out.println(str2.matches("[abc]{3,7}"));
       System.out.println(str3.matches("[abc]{3,7}"));

    }
    public static void QuestionMarkQuentifiers()
    {
       String str1="ac";
       String str2="abc";
       String str3="abbc";
       System.out.println(str1.matches("ab?c"));//true
       System.out.println(str2.matches("ab?c"));//true
       System.out.println(str3.matches("ab?c"));//false

    }
    


    public static void main(String[] args) {
        //DemoEquals();
       // DemoEqualsIgnoreCase();
       //compareStrings();
       //compareStringsIgnoreCasesensitive();
       String sentence ="   python java cpp     ";
       //IfStringContains(sentence);
         //Trim(sentence);  
        // Split(sentence);
        //SubString();
        //SubStringB2E();
        //IndexOf();
       // ValueOf();
        //lastIndexOf();
       // matches();
       /*  String str ="a";
        System.out.println(str.matches("."));//true

        System.out.println(str.matches("[abc]"));//true

        System.out.println(str.matches("[abc][vz]"));//false

        System.out.println(str.matches("[^abc]"));//false

        System.out.println(str.matches("[a-z1-7]"));//true

        System.out.println(str.matches("A|B"));//false

        System.out.println(str.matches("xz"));//false*/
         //CheckDigit();
          //CheckWord();
          //CheckNonDigit();
         // CheckSpaces();
         //CheckNonWord();
         //StarQuentifiers();
        // PlusQuentifiers();
         //ExactCountQuentifiers();
        // minAndMaxQuentifiers();
        QuestionMarkQuentifiers();
    }
} 