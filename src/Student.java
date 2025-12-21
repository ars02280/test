//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
  //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
  // to see how IntelliJ IDEA suggests fixing it.
 class Student  {
     private int id;
     private double gpa;
     private int credits;
     private String major;
     private String name;

     public Student(String name,int id, String major){
         this.name = name;
         this.id = id;
         this.major = major;
         this.gpa= 0.0;
         this.credits = 0;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public int getId() {
         return id;
     }

     public String getMajor() {
         return major;
     }

     public double getGpa() {
         return gpa;
     }

     public int getCredits() {
         return credits;
     }


     public void addCredits(int c){
          this.credits += c ;
     }
     public void updateGPA(double newGPA){
         this.  gpa = newGPA;
     }
    public boolean isHonors(){
         if (this.gpa >= 3.5){
             return true;
         }
         else  {

             return false;
         }
    }




    @Override
    public String toString(){
         return "Student{ " +this.name   + " major: " + this.major + " credits: " + this.credits + " gpa: " + this.gpa + "}";
    }



    }






