package com.example.constitutionbackend.config;

import com.example.constitutionbackend.model.Lesson;
import com.example.constitutionbackend.model.QuizQuestion;
import com.example.constitutionbackend.repository.LessonRepository;
import com.example.constitutionbackend.repository.QuizQuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder implements CommandLineRunner {

    private final LessonRepository lessonRepository;
    private final QuizQuestionRepository quizQuestionRepository;

    public DataSeeder(LessonRepository lessonRepository, QuizQuestionRepository quizQuestionRepository) {
        this.lessonRepository = lessonRepository;
        this.quizQuestionRepository = quizQuestionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        seedLessons();
        seedQuizQuestions();
    }

    private void seedLessons() {
        if (lessonRepository.count() == 0) {
            System.out.println("Seeding database with default lessons...");

            // PREAMBLE
            saveLesson("preamble", "Introduction to the Preamble", "The Preamble is the introductory statement of the Constitution of India. It expresses the fundamental values and guiding principles of the nation. It declares India as a Sovereign, Socialist, Secular, Democratic Republic and ensures Justice, Liberty, Equality and Fraternity to all citizens. It reflects the dreams and aspirations of the people of India and sets the moral direction for governance.");
            saveLesson("preamble", "Historical Background", "The Preamble is based on the Objectives Resolution introduced by Jawaharlal Nehru in 1946. The Constituent Assembly debated it thoroughly before adopting it. It reflects the ideals of the freedom struggle and the commitment to building a democratic and inclusive society.");
            saveLesson("preamble", "Key Terms Explained", "Sovereign means India is independent internally and externally. Socialist emphasizes reducing inequalities and promoting welfare policies. Secular ensures equal respect for all religions without state interference. Democratic means the government is elected by the people. Republic means the head of the state is elected and not hereditary.");
            saveLesson("preamble", "Importance in Interpretation", "Though not enforceable in courts, the Preamble plays an important role in interpreting constitutional provisions. The Supreme Court has referred to it in landmark judgments to uphold constitutional values.");
            saveLesson("preamble", "Republic Meaning", "Republic means supreme power rests with the people. In India, the President is elected by representatives of the people, symbolizing democratic sovereignty.");

            // RIGHTS
            saveLesson("rights", "Right to Equality (Articles 14-18)", "This right guarantees equality before law and equal protection of laws. It prohibits discrimination based on religion, race, caste, sex, or place of birth. It abolishes untouchability and titles, ensuring equal dignity for every citizen.");
            saveLesson("rights", "Right to Freedom (Articles 19-22)", "Citizens enjoy freedoms such as speech and expression, peaceful assembly, movement, residence, and profession. These freedoms strengthen democracy but are subject to reasonable restrictions.");
            saveLesson("rights", "Right Against Exploitation", "Prohibits human trafficking, forced labor, and child labor in hazardous industries. It protects vulnerable sections of society from exploitation.");
            saveLesson("rights", "Freedom of Religion", "Ensures freedom of conscience and the right to profess, practice and propagate religion. It upholds the secular character of the Indian state.");
            saveLesson("rights", "Cultural & Educational Rights", "Protects the rights of minorities to preserve their culture, language, and script. They can establish and manage educational institutions.");
            saveLesson("rights", "Right to Constitutional Remedies", "Described as the heart and soul of the Constitution, it allows citizens to approach courts when fundamental rights are violated.");

            // DUTIES
            saveLesson("duties", "Respect Constitution", "Citizens must respect the Constitution, national flag, and national anthem. This strengthens national unity and democratic values.");
            saveLesson("duties", "Promote Harmony", "Encourages unity beyond religious, linguistic, and regional differences to maintain national integration.");
            saveLesson("duties", "Protect Environment", "Citizens must safeguard forests, rivers, wildlife and natural resources to ensure sustainable development.");
            saveLesson("duties", "Develop Scientific Temper", "Promotes inquiry, reform, humanism, and critical thinking for national progress.");

            // DIRECTIVE PRINCIPLES
            saveLesson("directive", "Meaning of Directive Principles", "Directive Principles guide the state in policy-making to establish social and economic democracy. They aim to create a welfare state.");
            saveLesson("directive", "Welfare State Objective", "They promote public health, equal pay for equal work, protection of children, and reduction of income inequality.");
            saveLesson("directive", "Non-Justiciable Nature", "Though not enforceable by courts, they are fundamental in governance and influence policy decisions.");

            // AMENDMENTS
            saveLesson("amendments", "Need for Amendments", "Amendments ensure the Constitution remains dynamic and responsive to changing social and political needs.");
            saveLesson("amendments", "42nd Amendment", "The 42nd Amendment added Socialist and Secular to the Preamble and strengthened central powers.");
            saveLesson("amendments", "Basic Structure Doctrine", "The Supreme Court ruled that basic features like democracy and secularism cannot be amended.");

            // ABOUT
            saveLesson("about", "Adoption", "The Constitution was adopted on 26 November 1949 and came into force on 26 January 1950, celebrated as Republic Day.");
            saveLesson("about", "Longest Written Constitution", "India has the longest written constitution in the world with detailed governance provisions.");
            saveLesson("about", "Borrowed Features", "It incorporates features from USA (Fundamental Rights), UK (Parliamentary System), Ireland (Directive Principles), and Canada (Federalism).");
        }
    }

    private void saveLesson(String section, String title, String content) {
        Lesson lesson = new Lesson();
        lesson.setSection(section);
        lesson.setTitle(title);
        lesson.setContent(content);
        lesson.setVerified(true);
        lesson.setRejected(false);
        lessonRepository.save(lesson);
    }

    private void seedQuizQuestions() {
        if (quizQuestionRepository.count() == 0) {
            System.out.println("Seeding database with default quiz questions...");

            saveQuiz("What does Sovereign mean?", "Dependent", "Independent", "Religious", "", "Independent");
            saveQuiz("Article 14 ensures:", "Freedom", "Equality", "Religion", "", "Equality");
            saveQuiz("Right to Freedom is under Article:", "19", "21", "32", "", "19");
            saveQuiz("Directive Principles are:", "Enforceable", "Guidelines", "Optional", "", "Guidelines");
            saveQuiz("Republic means:", "King rule", "Elected head", "Military", "", "Elected head");
            saveQuiz("42nd Amendment added:", "Justice", "Socialist", "Rights", "", "Socialist");
            saveQuiz("Right against Exploitation prohibits:", "Voting", "Trafficking", "Taxes", "", "Trafficking");
            saveQuiz("Scientific temper is a:", "Right", "Duty", "Law", "", "Duty");
            saveQuiz("Constitution adopted in:", "1947", "1949", "1950", "", "1949");
            saveQuiz("Habeas Corpus protects:", "Liberty", "Equality", "Religion", "", "Liberty");
        }
    }

    private void saveQuiz(String question, String optA, String optB, String optC, String optD, String answer) {
        QuizQuestion q = new QuizQuestion();
        q.setQuestion(question);
        q.setOptionA(optA);
        q.setOptionB(optB);
        q.setOptionC(optC);
        q.setOptionD(optD);
        q.setAnswer(answer);
        quizQuestionRepository.save(q);
    }
}
