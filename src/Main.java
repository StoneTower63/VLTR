
public class Main {
    public static void main(String[] args) {

        int a = 2000000000;
        byte b = 100;
        short c = 30000;
        long d = 1000000000000000000L;
        float e = 1.1111111f;
        double f = 1.1111111111111111;

        System.out.println("Значение переменной a с целочисленным типом  int  равно " + a);
        System.out.println("Значение переменной b с целочисленным типом byte равно " + b);
        System.out.println("Значение переменной c с целочисленным типом short равно " + c);
        System.out.println("Значение переменной d с целочесленным типом long равно " + d);
        System.out.println("Значение переменной e с типом с плавающей точкой float равно " + e);
        System.out.println("Значение переменной f с типом с плавающей точкой double равно " + f);



        float g = 27.12f;
        long h = 987678965549L;
        float i = 2.786f;
        short j = 569;
        short k = -159;
        short l = 27897;
        byte m = 67;

        System.out.println(g);
        System.out.println(h);
        System.out.println(i);
        System.out.println(j);
        System.out.println(k);
        System.out.println(l);
        System.out.println(m);

        byte studentsLP = 23;
        byte studentsAS = 27;
        byte studentsEA = 30;
        short totalAmoundOfPaper = 480;
        int totalNumberOfStudents = studentsAS + studentsEA + studentsLP;
        int numberOfSheetsPerStudents = totalAmoundOfPaper / totalNumberOfStudents;

        System.out.println("На каждого ученика расчитанно " + numberOfSheetsPerStudents + " листов бумаги");

        byte inTwoMinutesTheMachineProducesBottlesInQuantity = 16;
        int inTwentyMinutes = inTwoMinutesTheMachineProducesBottlesInQuantity * 10;
        int perDay = (inTwentyMinutes * 3) * 24;
        int inThreeDays = perDay * 3;
        int inOneMonth = inThreeDays * 31;

        System.out.println("За 20 минут машина произвела " + inTwentyMinutes + " штук бутылок");
        System.out.println("За сутки машина произвела " + perDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + inThreeDays + " штук бутылок");
        System.out.println("За месяц машина произвела " + inOneMonth + " штук бутылок");

        byte totalNumberOfCans = 120;
        byte forOneClassOfWhitePaint = 2;
        byte forOneClassOfBrownPaint = 4;
        int forOneClass = forOneClassOfWhitePaint + forOneClassOfBrownPaint;
        int totalNumberOfClasses = totalNumberOfCans / forOneClass;
        int allWhitePaint = totalNumberOfClasses * forOneClassOfWhitePaint;
        int totalBrownPaint = totalNumberOfClasses * forOneClassOfBrownPaint;

        System.out.println("В школе, где " + totalNumberOfClasses + " классов, нужно " + allWhitePaint + " банок белой краски и " + totalBrownPaint + " банок коричневой краски");

        byte oneBananaInGrams = 80;
        byte oneHundredMilillitersOfMilkInGrams = 105;
        byte oneIceCreamBarInGrams = 100;
        byte oneEggInGrams = 70;

        int totalBananas = 5 * oneBananaInGrams;
        int totalMilk = 2 * oneHundredMilillitersOfMilkInGrams;
        int allIceCream = 2 * oneIceCreamBarInGrams;
        int totalEggs = 4 * oneEggInGrams;

        int totalWeightOfBreakfastInGrams = totalBananas + totalMilk + allIceCream + totalEggs;
        float totalWeightOfBreakfastInKilograms = totalWeightOfBreakfastInGrams / 1000f;

        System.out.println("Общий вес завтрака спортсменов в граммах равен " + totalWeightOfBreakfastInGrams + ", а в килограмах равен " + totalWeightOfBreakfastInKilograms);


        byte totalWeightToloseInKilograms = 7;
        short theMinimumAmountOfGramsAnAthleteCanLose = 250;
        short theMaximumAmountAnAthleteCanLoseInGrams = 500;
        int minimumSumOfDays = (totalWeightToloseInKilograms * 1000) / theMinimumAmountOfGramsAnAthleteCanLose;
        int sumOfDaysMaximum = (totalWeightToloseInKilograms * 1000) / theMaximumAmountAnAthleteCanLoseInGrams;
        int averageSumOfDays = (minimumSumOfDays + sumOfDaysMaximum) / 2;

        System.out.println("Если каждый день спортсмен будет терять по 250 грамм, то чтобы похудеть на 7 кг. ему понадобится " + minimumSumOfDays + " дней");
        System.out.println("Если каждый день спортсмен будет худеть на 500 грамм, то чтобы похудеть на 7 кг. ему понадобится " + sumOfDaysMaximum + " дней");
        System.out.println("В среднем чтобы похудеть на 7 кг. спортсмену понадобится " + averageSumOfDays + " день");


        int salaryOfMasha = 67760;
        int salaryOfDenis = 83690;
        int salaryOfKristina = 76230;
        float increaseByTenPercent = 0.1f;

        float increaseByTenPercentMasha = (salaryOfMasha * increaseByTenPercent) + salaryOfMasha;
        float increaseByTenPercentDenis = (salaryOfDenis * increaseByTenPercent) + salaryOfDenis;
        float increaseByTenPercentKristina = (salaryOfKristina * increaseByTenPercent) + salaryOfKristina;

        float mashaAnnualRevenueIncreasedBy = (increaseByTenPercentMasha *12) - (salaryOfMasha * 12);
        float denisAnnualRevenueIncreasedBy = (increaseByTenPercentDenis * 12) - (salaryOfDenis * 12);
        float kristinaAnnualRevenueIncreasedBy = (increaseByTenPercentKristina * 12) - (salaryOfKristina * 12);


        System.out.println("Маша теперь получает " + increaseByTenPercentMasha + " рублей. Годовой доход вырос на " + mashaAnnualRevenueIncreasedBy + " рублей");
        System.out.println("Денис теперь получает " + increaseByTenPercentDenis + " рублей. Годовой доход вырос на " + denisAnnualRevenueIncreasedBy + " рублей");
        System.out.println("Кристина теперь получает " + increaseByTenPercentKristina + " рублей. Годовой доход вырос на " + kristinaAnnualRevenueIncreasedBy + " рублей");

    }
}