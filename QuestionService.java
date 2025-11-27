public class QuestionService {
    Question[] questions = new Question[5];
    public QuestionService(){

        questions[0] = new Question(1, "Who is the CEO at Toshconsult?", "Tolani", "Bolaji", "Tosh", "Tosin","Tosh");
        questions[1] = new Question(2, "What's the most widely used language for frontend?", "C++", "Java", "Javascript", "Python", "Javascript");
        questions[2] = new Question(3,"What's the full meaning of API?", "App Page Integration", "Application Page Interservice", "Application Programming Interface", "Not included", "Application Programming Interface");
        questions[3] = new Question(4, "Who is the current Nigeria president (current year: 2025) ?", "PMB", "Tinubu", "Alao", "Tosh", "Tinubu");
        questions[4] = new Question(5, "What's the full meaning of OOP?", "Objective Observation Programming", "Object Oriented Programmer", "Object Oriented Programming", "None of the above", "Object Oriented Programming");

    }

    
}