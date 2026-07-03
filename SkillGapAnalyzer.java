import java.util.*;

public class SkillGapAnalyzer {

    static Scanner sc = new Scanner(System.in);
    static String[] skills = {
        "java","python","c","c++","javascript","typescript","html","css","sql","mongodb",
        "react","angular","vue","nodejs","express","springboot","hibernate","django","flask","fastapi",
        "machine learning","deep learning","ai","data science","nlp","computer vision","pytorch","tensorflow",
        "docker","kubernetes","aws","azure","gcp","linux","unix","shell scripting","git","github",
        "rest api","graphql","microservices","system design","dbms","operating systems","computer networks",
        "data structures","algorithms","problem solving","oops","design patterns","testing","selenium",
        "cyber security","ethical hacking","penetration testing","blockchain","web3","iot","embedded systems",
        "android","kotlin","swift","flutter","react native","ui design","ux design","figma","photoshop",
        "power bi","tableau","excel","statistics","r programming","matlab","big data","hadoop","spark",
        "devops","ci/cd","jenkins","ansible","terraform","cloud computing","networking","agile","scrum",
        "project management","communication","teamwork","time management","leadership","critical thinking",
        "business analysis","software engineering","api integration","backend development","frontend development",
        "full stack development","mobile development","game development","robotics","ar vr","quantum basics"
    };
    static String[] jobs = {
        "software engineer","java developer","python developer","c++ developer","frontend developer",
        "backend developer","full stack developer","web developer","mobile app developer","android developer",
        "iOS developer","flutter developer","react developer","angular developer","node.js developer",
        "data scientist","data analyst","data engineer","machine learning engineer","ai engineer",
        "devops engineer","cloud engineer","cyber security analyst","ethical hacker","network engineer",
        "system administrator","database administrator","blockchain developer","game developer",
        "ui ux designer","project manager","business analyst","software tester","qa engineer",
        "automation engineer","iot developer","embedded engineer","robotics engineer"
    };
    static int[][] jobSkillMap = {
        {0, 42, 43, 86},   // software engineer
        {0, 37, 15, 41},   // java developer
        {1, 24, 25, 26},   // python developer
        {3, 42, 43, 36},   // c++ developer
        {4, 5, 6, 7},      // frontend developer
        {0, 37, 15, 41},   // backend developer
        {0, 15, 37, 86},   // full stack developer
        {4, 5, 6, 7},      // web developer
        {59, 60, 61, 62},  // mobile app developer
        {59, 60, 37, 86},  // android developer
        {61, 62, 37, 86},  // iOS developer
        {21, 22, 23, 24},  // data scientist
        {24, 25, 26, 27},  // data analyst
        {28, 29, 30, 31},  // data engineer
        {28, 29, 14, 15},  // devops engineer
        {32, 33, 34, 35}   // cloud engineer
    };
    public static void main(String[] args) {

        System.out.println("===== SKILL GAP ANALYZER =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your CGPA: ");
        double cgpa = Double.parseDouble(sc.nextLine());

        System.out.println("\nEnter your skills (comma separated): ");
        System.out.println("Example: java, python, sql, html");
        String[] userSkills = sc.nextLine().toLowerCase().split(",");

        System.out.print("\nEnter your target job role: ");
        String targetJob = sc.nextLine().toLowerCase();

        analyze(name, cgpa, userSkills, targetJob);
    }
    static void analyze(String name, double cgpa, String[] userSkills, String targetJob) {

        System.out.println("\n==============================");
        System.out.println("SKILL GAP REPORT");
        System.out.println("==============================");

        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Target Job: " + targetJob);

        int jobIndex = findJobIndex(targetJob);

        if (jobIndex == -1) {
            System.out.println("\nJob role not found in database.");
            System.out.println("Try: software engineer, data scientist, backend developer etc.");
            return;
        }

        int[] required = jobSkillMap[jobIndex];

        ArrayList<String> missing = new ArrayList<>();
        int match = 0;

        System.out.println("\nRequired Skills:");

        for (int r : required) {

            String reqSkill = skills[r];
            System.out.println("- " + reqSkill);

            boolean found = false;

            for (String u : userSkills) {
                if (u.trim().equals(reqSkill)) {
                    found = true;
                    break;
                }
            }

            if (found) match++;
            else missing.add(reqSkill);
        }

        double percent = (double) match / required.length * 100;

        System.out.println("\nSkill Match: " + String.format("%.2f", percent) + "%");

        System.out.println("\nMissing Skills:");
        if (missing.isEmpty()) {
            System.out.println("None 🎉 You are job ready!");
        } else {
            for (String m : missing) {
                System.out.println("- " + m);
            }
        }

        System.out.println("\nLearning Suggestion:");
        if (percent < 40) {
            System.out.println("Focus on basics and programming fundamentals.");
        } else if (percent < 70) {
            System.out.println("Improve missing technical skills with projects.");
        } else {
            System.out.println("You are almost job-ready. Focus on advanced projects.");
        }

        System.out.println("\nJob Prediction:");
        if (cgpa >= 8.5 && percent > 70) {
            System.out.println("High chance for " + targetJob);
        } else if (cgpa >= 7.0 && percent > 50) {
            System.out.println("Moderate chance for " + targetJob);
        } else {
            System.out.println("Low chance for " + targetJob);
        }

        System.out.println("==============================");
    }
    static int findJobIndex(String job) {
        for (int i = 0; i < jobs.length; i++) {
            if (jobs[i].equalsIgnoreCase(job)) {
                return i;
            }
        }
        return -1;
    }
}