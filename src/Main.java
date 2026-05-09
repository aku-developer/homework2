//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int age = 17;
    if (age >= 18) {
        System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
    } else {
        System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
    }
    int degrees = 3;
    if (degrees < 5) {
        System.out.println("На улице " + degrees + " градусов , нужно надеть шапку");
    } else {
        System.out.println("На улице " + degrees + " градусов ,можно идти без шапки");
    }
    int speed = 50;
    if (speed >= 60) {
        System.out.println("Если скорость " + speed + ", придется заплатить штраф");
    } else {
        System.out.println("Если скорость " + speed + ", можно ездить спокойно");
    }
    int age2 = 6;

    boolean kindergartenAge = age2 >= 2 && age2 <= 6;
    boolean schoolAge = age2 >= 7 && age2 <= 17;
    boolean universityAge = age2 >= 18 && age2 <= 24;
    boolean workAge = age2 > 24;

    if (kindergartenAge) {
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в детский сад");
    } else if (schoolAge) {
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в школу");
    } else if (universityAge) {
        System.out.println("Если возраст человека равен " + age2 + ", то его место в университете");
    } else if (workAge) {
        System.out.println("Если возраст человека равен " + age2 + ", то ему пора ходить на работу");
    } else {
        System.out.println("Человек еще слишком мал");
    }
    int age3 = 19;

    boolean cantUse = age3 < 5;
    boolean useWithParents = age3 >= 5 && age3 <= 14;

    if (cantUse) {
        System.out.println("Если возраст ребенка равен " + age3 +
                ", то он не может кататься на аттракционе");
    } else if (useWithParents) {
        System.out.println("Если возраст ребенка равен " + age3 +
                ", то можно кататься на аттракционе в сопровождении");
    } else {
        System.out.println("Если возраст ребенка равен " + age3 +
                ", то можно кататься без сопровождения");
    }
    int passengers=20;
    if(passengers <= 60) {
        System.out.println("Есть сидячие места");
    } else if(passengers >=60) {
        System.out.println("Сидячих мест не осталось");
    } else {
        System.out.println("Мест не осталось");
    }
int one=9;
int two=6;
int three=11;
if(one > two && two > three) {
    System.out.println("Наибольшее число " + one);
} else if(two > one && two > three) {
    System.out.println("Наибольшее число " + two);
} else {
    System.out.println("Наибольшее  число "+ three);
}
}