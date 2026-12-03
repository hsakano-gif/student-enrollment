public class Student {
    private String firstN;
    private String lastN;
    private int gradYear;
    private Course subOne;
    private Course subTwo;
    private Course subThree;
    private Course subFour;
    private Course subFive;

    public Student(String firstN, String lastN, int gradYear, Course subOne, 
        Course subTwo, Course subThree, Course subFour, Course subFive){
            this.firstN = firstN;
            this.lastN = lastN;
            this.gradYear = gradYear;
            this.subOne = subOne;
            this.subTwo = subTwo;
            this.subThree = subThree;
            this.subFour = subFour;
            this.subFive= subFive;

    }

    public boolean isEnrolledIn(Course sub){
        boolean subChecker = false;
        if(sub.equals(subOne)||sub.equals(subTwo)||sub.equals(subThree)||sub.equals(subFour)||sub.equals(subFive)){
            subChecker = true;
        };

        return subChecker;
    }

    public String toString(){
        return firstN + " " + lastN + "(" + gradYear + ")" + "\n" + "1. " + subOne + "\n" + "2. " + subTwo + "\n" + "3. " + subThree + "\n" + "4. " + subFour + "\n" + "5. " + subFive;
    }

    public static boolean takesSubject(Student one, String coursethis){
        boolean studentsSubjectChecker;
        if(one.subOne.getSubject().equals(coursethis)||one.subTwo.getSubject().equals(coursethis)||one.subThree.getSubject().equals(coursethis)
            ||one.subFour.getSubject().equals(coursethis)||one.subFive.getSubject().equals(coursethis)){
            studentsSubjectChecker = true;
        } else{
            studentsSubjectChecker = false;
        }
        return studentsSubjectChecker;
    }



    
    
}
