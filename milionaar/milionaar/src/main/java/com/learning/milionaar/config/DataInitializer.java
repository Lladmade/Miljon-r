package com.learning.milionaar.config;

import com.learning.milionaar.model.Question;
import com.learning.milionaar.service.QuestionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final QuestionService questionService;

    public DataInitializer(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void run(String... args) {
        if (questionService.getQuestionsCount() > 0) {
            return;
        }

        questionService.addQuestion(new Question(
                "Mida sümboliseerivad Eesti lipu värvid?",
                "Taevas, maa, vabadus", "Vee, mets, lumi", "Pilv, öö, vabadus", "Taevas, mets, vabadus", 1, 1
        ));
        questionService.addQuestion(new Question(
                "Austraalia pealinn",
                "Sydney", "Kanberra", "Jakarta", "Liverpool", 2, 1
        ));
        questionService.addQuestion(new Question(
                "Järgmised pii numbrid pärast arvu 3,14",
                "25", "64", "37", "15", 4, 1
        ));
        questionService.addQuestion(new Question(
                "Mitu aastat kestis saja-aastane sõda?",
                "100", "97", "116", "128", 3, 2
        ));
        questionService.addQuestion(new Question(
                "Mis värvi sa saad, kui segada roosat ja rohelist?",
                "tumesinine", "hallikaspruun", "tume lilla", "soo värv", 2, 2
        ));
        questionService.addQuestion(new Question(
                "Must, ühel jalal seistes",
                "valgusfoor", "pumbaseade (seade, mida kasutatakse õli eraldamiseks)", "Niger ilma ühe jalata", "must haigur", 3, 2
        ));
        questionService.addQuestion(new Question(
                "Milline loom on tegelikult surematu? (välja arvatud füüsiline kontakt)",
                "Homarus americanus (homaar/омар)", "Turritopsis dohrni (meduus/медуза)", "Tardigrada (tardigraad/тихоходка)", "Amblyocarenum (ämblik/паук)", 2, 2
        ));
        questionService.addQuestion(new Question(
                "Maailma enimmüüdud mänguseeria",
                "Mario", "GTA (Grand Theft Auto)", "Tetris", "Minecraft", 2, 2
        ));
        questionService.addQuestion(new Question(
                "Miks inimesed alustasid pidusöögil klaase kokku kõlistavad?",
                "Klaasi tugevuse testimiseks", "Lidne uskumus", "See on lihtsalt aadlietikett", "Kontrollimaks, kas klaas on mürgitatud", 4, 2
        ));
        questionService.addQuestion(new Question(
                "Miks inimesed alustasid pidusöögil klaase kokku kõlistavad?",
                "Klaasi tugevuse testimiseks", "Lidne uskumus", "See on lihtsalt aadlietikett", "Kontrollimaks, kas klaas on mürgitatud", 4, 2
        ));
        questionService.addQuestion(new Question(
                "Millises riigis on naisel hariduse omandamine ebaseaduslik?",
                "Laos", "Somali", "Afganistan", "Kuba", 2, 2
        ));
    }
}