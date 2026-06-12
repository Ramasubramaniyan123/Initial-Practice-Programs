class Main {
    public static void main(String[] args) {
        System.out.println("Average Marks of Each Student in Each Year");
        int[][][][] tensor = {
            {
                { {78, 85}, {90, 88}, {84, 92} }, 
                { {81, 76}, {79, 85}, {88, 91} }, 
                { {82, 89}, {90, 94}, {88, 87} }, 
                { {86, 88}, {84, 82}, {90, 91} }  
            },
            { 
                { {65, 70}, {68, 72}, {71, 75} },
                { {72, 77}, {74, 80}, {79, 83} },
                { {80, 85}, {84, 88}, {86, 90} },
                { {88, 90}, {92, 93}, {95, 96} }
            },
            {
                { {55, 60}, {58, 62}, {61, 64} },
                { {65, 68}, {70, 72}, {73, 75} },
                { {78, 80}, {82, 83}, {85, 86} },
                { {88, 89}, {90, 91}, {92, 93} }
            },
            { 
                { {90, 92}, {94, 96}, {98, 99} },
                { {88, 89}, {90, 92}, {91, 93} },
                { {85, 87}, {88, 89}, {90, 91} },
                { {92, 93}, {94, 95}, {96, 97} }
            },
            { 
                { {45, 50}, {55, 60}, {65, 70} },
                { {60, 62}, {64, 68}, {70, 72} },
                { {72, 74}, {76, 78}, {80, 82} },
                { {84, 86}, {88, 89}, {90, 92} }
            }
        };

  
        for (int student = 0; student < tensor.length; student++) {
            System.out.println("\nStudent " + (student + 1) + ":");
            for (int year = 0; year < tensor[student].length; year++) {
                int sum = 0;
                int count = 0;
                for (int subject = 0; subject < tensor[student][year].length; subject++) {
                    for (int test = 0; test < tensor[student][year][subject].length; test++) {
                        sum += tensor[student][year][subject][test];
                        count++;
                    }
                }
                double average = (double) sum / count;
                System.out.println("  Year " + (year + 1) + " average: " + average);
            }
        }
    }
}
