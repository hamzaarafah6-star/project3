package club;

import java.util.Arrays;

public class medical_staff extends employee {
//private boolean MedKitReady;
//private int numofinjuredplayers;
//boolean medk ,int nofinj,
String[][]med=new String [6][7];
static int currentRow=0;
    public medical_staff (){}
public medical_staff(String sec, int w, String s,String name,String nat,int sa,int ag){
super(sec,w,s,name,nat,sa,ag);
//MedKitReady=medk;
//numofinjuredplayers=nofinj;
}


public void setmedkitReady( boolean medk ){}
//MedKitReady=medk;} 
//public boolean getmedkitReady(){
//return MedKitReady;} 
//public void setnumofinjuredplayers(int nofinj){numofinjuredplayers = nofinj;}        
//public int getnumofinjuredplayers(){return numofinjuredplayers;}
//public String kitsreadyornot(){
//if(MedKitReady){return "Ready";}
//else{return "n't Ready";}
////if(MedKitReady)=if(MedKitReady==true)
//}


public  void fillarray(){
med[0][0]="Name";
med[0][1]="Age";
med[0][2]="Nationality";
med[0][3]="Salary";
med[0][4]="Club Section";
med[0][5]="Shift";
med[0][6]="Work Hours";
//for (int x=1;x<=5;x++){med[x][0]=name;}
//for(int y=1;y<=5;y++){med[y][1]=""+age;}
//for(int z=1;z<=5;z++){med[z][2]=nationality;}
//for(int e=1;e<=5;e++){med[e][3]=""+salary;}
//for(int h=1;h<=5;h++){med[h][4]=ClubSection;}
//for(int p=1;p<=5;p++){med[p][5]=Shift;}
//for(int t=1;t<=5;t++){med[t][6]=""+Workhours;}
 med[currentRow][0] = name;
    med[currentRow][1] = "" + age;
    med[currentRow][2] = nationality;
    med[currentRow][3] = "" + salary;
    med[currentRow][4] = ClubSection;
    med[currentRow][5] = Shift;
    med[currentRow][6] = "" + Workhours;

    currentRow++; // عشان الكائن اللي بعده يكتب في الصف اللي بعده
}



//@Override
//public void print_info(){
//fillarray();
//System.out.println("Medical Staffs' Schedule: ");
//System.out.println(Arrays.deepToString(med));}
//
////print the ARRAY 
////System.out.println("Number of injured players is  "+numofinjuredplayers );
////System.out.println("Medical kit is"+kitsreadyornot());
////System.out.println("The shift is "+Shift);
////System.out.println("Doctor "+checking(check));
///* دول في الجدول عشان في دكاتره هتبقا عملت تشيك وفي لا نفس الكلام الشيفت في ناس هتبقا الصبح وفي ناس بل*/}
//
//}

@Override
public void print_info(){
    fillarray(); // لازم يتنادى الأول عشان يملأ المصفوفة
    System.out.println("Medical Staffs' Schedule: ");
    for (int i = 0; i < med.length; i++) {
        if (med[i][0] != null) { // اطبع الصفوف اللي فيها بيانات
            for (int j = 0; j < med[i].length; j++) {
                System.out.print(med[i][j] + "\t"); // اطبع كل عمود
            }
            System.out.println(); // ينزل سطر بعد كل صف
        }
    }
}
}




























