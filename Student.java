public class Student {
    String firstN;
    String lastN;
    int gradYear;
    Course subOne;
    Course subTwo;
    Course subThree;
    Course subFour;
    Course subFive;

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
        return firstN + " " + lastN + "(" + gradYear + ")";
    }

    public static boolean takesSubject(Student one, String coursethis){
        boolean studentsSubjectChecker;
        if(one.subOne.subject.equals(coursethis)||one.subTwo.subject.equals(coursethis)||one.subThree.subject.equals(coursethis)
            ||one.subFour.subject.equals(coursethis)||one.subFive.subject.equals(coursethis)){
            studentsSubjectChecker = true;
        } else{
            studentsSubjectChecker = false;
        }
        return studentsSubjectChecker;
    }



    
    
}
