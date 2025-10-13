// In GamingEasyBank.java
package com.moorixlabs.quizzyy.Quiz.Gaming.Easy;

import com.moorixlabs.quizzyy.Question;
import com.moorixlabs.quizzyy.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GamingEasyBank {

    public static List<Question> getEnglishQuestions() {
        List<Question> questions = new ArrayList<>();

        // Original 10 Questions
        questions.add(new Question("Who is the main character in this video game series?", Arrays.asList("Luigi", "Mario", "Bowser", "Toad"), 1, R.drawable.mario));
        questions.add(new Question("In 'Minecraft', what tool is used to mine stone?", Arrays.asList("Axe", "Shovel", "Hoe", "Pickaxe"), 3, R.drawable.minecraft));
        questions.add(new Question("Which company developed the game 'Fortnite'?", Arrays.asList("EA", "Ubisoft", "Epic Games", "Activision"), 2, R.drawable.fortnite));
        questions.add(new Question("What is the name of the fast, blue hedgehog?", Arrays.asList("Knuckles", "Tails", "Sonic", "Shadow"), 2, R.drawable.sonic));
        questions.add(new Question("In 'The Legend of Zelda', what is the name of the hero?", Arrays.asList("Zelda", "Ganon", "Link", "Impa"), 2, R.drawable.zelda));
        questions.add(new Question("Which Pokémon is known as the 'Electric Mouse'?", Arrays.asList("Charmander", "Squirtle", "Bulbasaur", "Pikachu"), 3, R.drawable.pikachu));
        questions.add(new Question("In 'Among Us', what is the goal of the Crewmates?", Arrays.asList("Sabotage the ship", "Find the Impostor", "Complete all tasks", "Call meetings"), 2, R.drawable.amongus));
        questions.add(new Question("Which company is the creator of the PlayStation console?", Arrays.asList("Microsoft", "Nintendo", "Sega", "Sony"), 3, R.drawable.playstation));
        questions.add(new Question("In 'Angry Birds', what are launched from a slingshot?", Arrays.asList("Stones", "Birds", "Bombs", "Eggs"), 1, R.drawable.bird));
        questions.add(new Question("What does Pac-Man eat to gain the ability to eat ghosts?", Arrays.asList("Cherry", "Power Pellet", "Apple", "Ghost"), 1, R.drawable.pacman));

        // New 10 Questions
        questions.add(new Question("What device do you typically use to play video games on a TV?", Arrays.asList("Smartphone", "Console", "Tablet", "Computer"), 1, R.drawable.console));
        questions.add(new Question("What is the main currency in Fortnite called?", Arrays.asList("Gold", "V-Bucks", "Coins", "Gems"), 1, R.drawable.vbucks));
        questions.add(new Question("In 'Among Us', what is the role of the impostor?", Arrays.asList("Fix tasks", "Report dead bodies", "Sabotage and kill", "Collect coins"), 2, R.drawable.amongus)); // Using amongus image again
        questions.add(new Question("What is the name of the city in Grand Theft Auto: San Andreas?", Arrays.asList("Los Santos", "Vice City", "Liberty City", "San Fierro"), 0, R.drawable.gtasa));
        questions.add(new Question("What is the main objective in a 'Battle Royale' game?", Arrays.asList("Build houses", "Collect coins", "Be the last player alive", "Complete quests"), 2, R.drawable.battle));
        questions.add(new Question("Which game series is about farming and life simulation in a village?", Arrays.asList("Stardew Valley", "Fortnite", "Call of Duty", "League of Legends"), 0, R.drawable.village));
        questions.add(new Question("Which game involves running endlessly on train tracks to escape an inspector?", Arrays.asList("Temple Run", "Tetris", "Subway Surfers", "Flappy Bird"), 2, R.drawable.subway));
        questions.add(new Question("In 'Cut the Rope', what is the main goal?", Arrays.asList("Feed the candy to Om Nom", "Catch falling stars", "Build structures", "Avoid obstacles"), 0, R.drawable.ctr));
        questions.add(new Question("In FIFA games, what sport do you play?", Arrays.asList("Basketball", "Soccer", "Tennis", "Baseball"), 1, R.drawable.fifa));
        questions.add(new Question("What is the name of the adventurer in the 'Tomb Raider' series?", Arrays.asList("Samus Aran", "Jill Valentine", "Lara Croft", "Aloy"), 2, R.drawable.lara));

        return questions;
    }

    public static List<Question> getArabicQuestions() {
        List<Question> questions = new ArrayList<>();

        // Original 10 Questions
        questions.add(new Question("من هي الشخصية الرئيسية في سلسلة ألعاب الفيديو هذه؟", Arrays.asList("لويجي", "ماريو", "باوزر", "تود"), 1, R.drawable.mario));
        questions.add(new Question("في 'ماينكرافت'، ما هي الأداة المستخدمة لتعدين الحجر؟", Arrays.asList("فأس", "مجرفة", "معزقة", "فأس حفر"), 3, R.drawable.minecraft));
        questions.add(new Question("أي شركة قامت بتطوير لعبة 'فورتنايت'؟", Arrays.asList("EA", "Ubisoft", "Epic Games", "Activision"), 2, R.drawable.fortnite));
        questions.add(new Question("ما هو اسم القنفذ الأزرق السريع؟", Arrays.asList("ناكلز", "تيلز", "سونيك", "شادو"), 2, R.drawable.sonic));
        questions.add(new Question("في 'أسطورة زيلدا'، ما هو اسم البطل؟", Arrays.asList("زيلدا", "غانون", "لينك", "إيمبا"), 2, R.drawable.zelda));
        questions.add(new Question("أي بوكيمون يُعرف بـ 'الفأر الكهربائي'؟", Arrays.asList("تشارماندر", "سكويرتل", "بلباسور", "بيكاتشو"), 3, R.drawable.pikachu));
        questions.add(new Question("في 'أمونغ أس'، ما هو هدف طاقم السفينة؟", Arrays.asList("تخريب السفينة", "إيجاد المحتال", "إكمال جميع المهام", "عقد اجتماعات"), 2, R.drawable.amongus));
        questions.add(new Question("أي شركة ابتكرت جهاز 'بلاي ستيشن'؟", Arrays.asList("مايكروسوفت", "نينتندو", "سيجا", "سوني"), 3, R.drawable.playstation));
        questions.add(new Question("في 'الطيور الغاضبة'، ما الذي يتم إطلاقه من المقلاع؟", Arrays.asList("حجارة", "طيور", "قنابل", "بيض"), 1, R.drawable.bird));
        questions.add(new Question("ماذا يأكل 'باك مان' ليتمكن من أكل الأشباح؟", Arrays.asList("كرز", "حبة طاقة", "تفاحة", "شبح"), 1, R.drawable.pacman));

        // New 10 Questions
        questions.add(new Question("ما هو الجهاز الذي تستخدمه عادةً للعب ألعاب الفيديو على التلفزيون؟", Arrays.asList("هاتف ذكي", "كونسول", "جهاز لوحي", "كمبيوتر"), 1, R.drawable.console));
        questions.add(new Question("ماذا تسمى العملة الرئيسية في لعبة فورتنايت؟", Arrays.asList("ذهب", "في-بكس", "عملات", "جواهر"), 1, R.drawable.vbucks));
        questions.add(new Question("في 'أمونغ أس'، ما هو دور المحتال؟", Arrays.asList("إصلاح المهام", "الإبلاغ عن الجثث", "التخريب والقتل", "جمع العملات"), 2, R.drawable.amongus));
        questions.add(new Question("ما اسم المدينة التي تدور فيها أحداث لعبة Grand Theft Auto: San Andreas؟", Arrays.asList("لوس سانتوس", "فايس سيتي", "ليبرتي سيتي", "سان فييرو"), 0, R.drawable.gtasa));
        questions.add(new Question("ما هو الهدف الرئيسي في لعبة 'باتل رويال'؟", Arrays.asList("بناء المنازل", "جمع العملات", "أن تكون آخر لاعب على قيد الحياة", "إكمال المهام"), 2, R.drawable.battle));
        questions.add(new Question("أي سلسلة ألعاب تدور حول الزراعة ومحاكاة الحياة في قرية؟", Arrays.asList("Stardew Valley", "Fortnite", "Call of Duty", "League of Legends"), 0, R.drawable.village));
        questions.add(new Question("أي لعبة تتضمن الركض بلا نهاية على مسارات القطار للهروب من مفتش؟", Arrays.asList("Temple Run", "Tetris", "Subway Surfers", "Flappy Bird"), 2, R.drawable.subway));
        questions.add(new Question("في لعبة 'Cut the Rope'، ما هو الهدف الرئيسي؟", Arrays.asList("إطعام الحلوى لـ Om Nom", "التقاط النجوم المتساقطة", "بناء الهياكل", "تجنب العقبات"), 0, R.drawable.ctr));
        questions.add(new Question("في ألعاب FIFA، ما هي الرياضة التي تلعبها؟", Arrays.asList("كرة السلة", "كرة القدم", "التنس", "البيسبول"), 1, R.drawable.fifa));
        questions.add(new Question("ما هو اسم المغامرة في سلسلة 'Tomb Raider'؟", Arrays.asList("ساموس أران", "جيل فالنتاين", "لارا كروفت", "ألوي"), 2, R.drawable.lara));

        return questions;
    }
}