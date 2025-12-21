//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
  // to see how IntelliJ IDEA suggests fixing it.
 class Student  {
     private int id;
     private double gpa;
     private int credits;
     private String major;
     private String name;


     public void addCredits(int c){
          this.credits += c ;
     }
     public void updateGPA(double newGPA){
         this.gpa = newGPA;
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
         return "Student{ " +this.name + " major: " + this.major + " credits: " + this.credits + " gpa: " + this.gpa + "}";
    }



    }


  IO.println(String.format("Hello and welcome!"));

  for (int i = 1; i <= 5; i++) {
    //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
    // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
    IO.println("i = " + i);
  }
}
