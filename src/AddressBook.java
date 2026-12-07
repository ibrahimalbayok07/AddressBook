import java.util.Scanner;
public class AddressBook {


    public static void main(String[] args) {
        Scanner s =new Scanner (System.in);
        String name []=new String[100];
       String number []=new String[100];
        String type []=new String[100];
        int count=0;
         
         System.out.println("Welcome to our Address book, please to find what you want");
        while(true){
        System.out.println(" 1-Add new contact"
                       +"\n 2-Search by name"
                       +"\n 3-Search by number"
                       +"\n 4-Delete contact by name" 
                       +"\n 5-Delete cntact by number "
                       +"\n 6-Show all contacts"
                       +"\n 7-Exit"
                       +"\n Enter your choice from the list" );
                 
                  int choice =s.nextInt();
                   s.nextLine();// هـذا السطر هو "المفتاح" لتنظيف الذاكرة بعد الرقم
                   //لكي تكون الذاكرة نظيفة تماماً عندما نطلب من المستخدم إدخال الاسم في الخطوة القادمة".

                   if (choice==7){
                   System.out.println("[End the program , Good bye.]");
                      break;                        
                     }
                   if(choice>7||choice<1){
                      System.out.println("|<Error in input>| ");
                                      continue;
                   }if (choice==1){
                       boolean isExist=false;
                   if(count<100){
                   System.out.println("Add new numeber ");
                   String num =s.nextLine();
                   for(int i=0;i<count;i++){
                   if(number[i].equals(num)){
                   isExist=true;
                   break;
                   }
                   }if (isExist){System.out.println("Input failed: This number already exists.");}
                   else {    number [count]=num;
                           
                         System.out.println("Enter the name");   
                         name [count] =s.nextLine().toLowerCase();
                         
                       System.out.println("choose the type(Family , Personal ,Work ,other )");
                      
                       type[count] = s.nextLine().toLowerCase();
                       if(type[count].equalsIgnoreCase("family")){
                       type[count]="Family";
                       }
                  else if(type[count].equalsIgnoreCase("personal")){
                        type[count]="Personal";
                      }
                  else if(type[count].equalsIgnoreCase("Work")){
                        type[count]="Work";
                     }  
                  else{type[count]="other";
                  System.out.println("Note: Invalid type entered. System set it to 'Other' by default.");
                  }                   
                      System.out.println("the name  :"+name[count]+"\nthe number:"+number[count]+"\nthe tupe :"+type[count]);
                      count++;
                      System.out.println("<<< Added Successfully >>>");
                    }
                    }else{ System.out.println("Contact list is full!");}
                   }if(choice==2){
                         boolean flag = false;
                      if (count==0){System.out.println("The contact list is empty ! ");}
                      else{
                     System.out.println(" Enter the name ");
                     String value=s.nextLine().toLowerCase();
                     System.out.println("--- Search Results ---");
                      for(int i=0;i<count;i++){//للبحث عن جزء من النص
                          if(name[i].contains(value)){
                               System.out.println("(" + name[i] + ", " + type[i] + ", " + number[i] + ")");
                          flag=true;
                          // لم نضع break هنا لكي يستمر في البحث عن أسماء أخرى مشابهة
                          }
                          }                          
                           if(!flag){System.out.println("this name not found");}
                      
                      }
                      } if(choice==3){ 
                           boolean flag = false;
                        if (count==0){System.out.println("the contact is empty ");}
                        else{
                            System.out.println("Enter the number ");  
                     String numSearch =s.nextLine();
                      for( int i=0;i<count;i++){
                          if(numSearch.equals(number[i])){
                              System.out.println("Found -> Name: " + name[i] + " | Type: " + type[i]);
                             flag=true;
                          }
                          }
                        if(!flag){System.out.println("!Not found ");}
                        
                        }
                    }if (choice==4){
                           int deletedCount = 0;

                         boolean flag = false;
                        if (count==0){System.out.println("the contact is empty" );continue;}
                        
                        else{ System.out.println("Enter the name that you want delte his information  ");  
                   String nameDelte=s.nextLine();
                 for(int i=0;i<count;){
                     if(name[i].equalsIgnoreCase(nameDelte)){
                         //هنا سوف نعمل لوب من المكان المراد حذفه الى ما قبل النهية بواحد  لانه تقل طول المصفوفة
                         for(int j=i;j<count-1;j++){
                     name[j]=name[j+1];
                     number[j]=number[j+1];
                     type[j]=type[j+1];
                      }   count--;//هنا ينقص عدد عناصر الفعلية
                     //لمنع التكرار في النهاية  زي التنظيف
                    
                     flag=true;
                     deletedCount++;
                     }
                     else{i++;}// ننتقل للعنصر التالي فقط إذا لم نجد تطابق
                     }
                     }
                     if (deletedCount > 0) {   System.out.println("<-> succsee delte <->");

            System.out.println("<<< number of contact: " + deletedCount + " records deleted .");}
                      if(!flag){System.out.println("! Not found: This name does not exist.");}
                     
                     
                    }if (choice==5){ 
                      int deletedCount = 0; // عداد لمعرفة كم سجل تم حذفه

                          boolean flag = false;
                      if (count==0){System.out.println("the contact is empty ");continue;}
                        else{ System.out.println("Enter the number that you want delte his information  ");  
                   String nDelte=s.nextLine();
                 for( int i=0;i<count;){
                     if(number[i].equals(nDelte)){
                        for(int j=i;j<count-1;j++){
                     name[j]=name[j+1];
                     number[j]=number[j+1];
                     type[j]=type[j+1];
                     }
                         count--;
                   
                      flag=true;
                      deletedCount++;                   
                     }
                     else{i++;}
                     }
                     }  if (deletedCount > 0){System.out.println("#succsee delte.");}

                             System.out.println("<<< number of contact: " + deletedCount + " records deleted .");

                     if(!flag){System.out.println("Not found: This number does not exist.");}   
        
                     }if(choice==6){
                      if(count==0){System.out.println("There are not any contacts ");}  
                      else{System.out.println("numbers of contacts is: "+count);
                      for(int i=0;i<count;i++){   
                          System.out.println("(" + name[i] + ", " + type[i] + ", " + number[i] + ")");}
                     }
                     }
                     
                     }
                     }
                     }
