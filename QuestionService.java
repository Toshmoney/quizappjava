import java.util.Scanner;
public class QuestionService {
    Question[] questions = new Question[5];
    String[] selections = new String[5];
    public QuestionService(){

        questions[0] = new Question(1, "Who is the CEO at Toshconsult?", "Tolani", "Bolaji", "Tosh", "Tosin","Tosh");
        questions[1] = new Question(2, "What's the most widely used language for frontend?", "C++", "Java", "Javascript", "Python", "Javascript");
        questions[2] = new Question(3,"What's the full meaning of API?", "App Page Integration", "Application Page Interservice", "Application Programming Interface", "Not included", "Application Programming Interface");
        questions[3] = new Question(4, "Who is the current Nigeria president (current year: 2025) ?", "PMB", "Tinubu", "Alao", "Tosh", "Tinubu");
        questions[4] = new Question(5, "What's the full meaning of OOP?", "Objective Observation Programming", "Object Oriented Programmer", "Object Oriented Programming", "None of the above", "Object Oriented Programming");

    }

    public void playQuiz(){

        int i = 0;

        for (Question qst : questions){
            System.out.println(qst.getId() + " > " + qst.getQuestion() + "\n");
            System.out.println("option 1 " + qst.getOption1());
            System.out.println("option 2 " + qst.getOption2());
            System.out.println("option 3 " + qst.getOption3());
            System.out.println("option 4 " + qst.getOption4());

            System.out.println("Your answer here: ");

            Scanner input = new Scanner(System.in);
            selections[i++] = input.nextLine();

        }

        
    }

    public void getScore(){
        
        int score = 0;
        int totalAnswered = selections.length;
        int wrongAns = 0;


        for(int i = 0; i < selections.length; i++){

            String questionAnswer = questions[i].getAnswer();
            String userAnswer = selections[i];

            if(userAnswer.equals(questionAnswer)){
                score ++;
            }else{
                wrongAns++;
            }

        }

        boolean noWrong = wrongAns == 0;

        System.out.println("You attempted "+ totalAnswered + " out of " + questions.length + " questions and scored " + score);

        if(noWrong){
            System.out.println("You did well, no wrong answer!");
        }

    }

    
}