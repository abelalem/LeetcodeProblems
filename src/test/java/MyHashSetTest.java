import org.abelalem.leetcode_problem.MyHashSet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MyHashSetTest {
    @Test
    void testcase1() {
        MyHashSet myHashSet = new MyHashSet();
        String[] inputCommands = {"add","add","contains","contains","add","contains","remove","contains"};
        int[] inputValues = {1,2,1,3,2,2,2,2};
        Boolean[] expected = {null,null,true,false,null,true,null,false};
        Boolean[] result = new Boolean[expected.length];

        for(int i = 0; i < inputCommands.length; i++) {
            switch(inputCommands[i]) {
                case "add" -> {
                    myHashSet.add(inputValues[i]);
                    result[i] = null;
                }
                case "contains" -> {
                    result[i] = myHashSet.contains(inputValues[i]);
                }
                case "remove" -> {
                    myHashSet.remove(inputValues[i]);
                    result[i] = null;
                }
            }
        }

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcase2() {
        MyHashSet myHashSet = new MyHashSet();
        String[] inputCommands = {
                "contains","remove","add","add","contains",
                "remove","contains","contains","add","add",
                "add","add","remove","add","add","add",
                "add","add","add","add","add","add","add",
                "contains","add","contains","add","add",
                "contains","add","add","remove","add","add",
                "add","add","add","contains","add","add",
                "add","remove","contains","add","contains",
                "add","add","add","add","add","contains","remove",
                "remove","add","remove","contains","add","remove",
                "add","add","add","add","contains","contains",
                "add","remove","remove","remove","remove","add",
                "add","contains","add","add","remove","add","add",
                "add","add","add","add","add","add","remove","add",
                "remove","remove","add","remove","add","remove",
                "add","add","add","remove","remove","remove",
                "add","contains","add"
        };
        int[] inputValues = {72,91,48,41,96,87,48,49,84,82,24,7,56,87,81,55,19,40,68,23,80,53,76,93,95,95,67,31,80,62,73,97,33,28,62,81,57,40,11,89,28,97,86,20,5,77,52,57,88,20,48,42,86,49,62,53,43,98,32,15,42,50,19,32,67,84,60,8,85,43,59,65,40,81,55,56,54,59,78,53,0,24,7,53,33,69,86,7,1,16,58,61,34,53,84,21,58,25,45,3};
        Boolean[] expected = {false,null,null,null,false,null,true,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,false,null,true,null,null,true,null,null,null,null,null,null,null,null,true,null,null,null,null,false,null,false,null,null,null,null,null,true,null,null,null,null,true,null,null,null,null,null,null,true,true,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,false,null};
        Boolean[] result = new Boolean[expected.length];

        for(int i = 0; i < inputCommands.length; i++) {
            switch(inputCommands[i]) {
                case "add" -> {
                    myHashSet.add(inputValues[i]);
                    result[i] = null;
                }
                case "contains" -> {
                    result[i] = myHashSet.contains(inputValues[i]);
                }
                case "remove" -> {
                    myHashSet.remove(inputValues[i]);
                    result[i] = null;
                }
            }
        }

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcase3() {
        MyHashSet myHashSet = new MyHashSet();
        String[] inputCommands = {"add","add","remove","remove","contains"};
        int[] inputValues = {5,1005,5,1005,1005};
        Boolean[] expected = {null,null,null,null,false};
        Boolean[] result = new Boolean[expected.length];

        for(int i = 0; i < inputCommands.length; i++) {
            switch(inputCommands[i]) {
                case "add" -> {
                    myHashSet.add(inputValues[i]);
                    result[i] = null;
                }
                case "contains" -> {
                    result[i] = myHashSet.contains(inputValues[i]);
                }
                case "remove" -> {
                    myHashSet.remove(inputValues[i]);
                    result[i] = null;
                }
            }
        }

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcase4() {
        MyHashSet myHashSet = new MyHashSet();
        String[] inputCommands = {"add","add","contains","remove","add","remove","add","add","add","add","add","contains","contains","remove","contains","add","contains","contains","add","add","remove","remove","add","add","add","add","add","contains","add","add","remove","add","add","remove","contains","contains","contains","add","remove","remove","add","add","add","add","add","remove","contains","add","remove","remove","add","add","add","add","add","add","remove","remove","remove","add","add","contains","remove","contains","add","contains","remove","add","add","add","add","remove","add","add","add","add","add","add","add","contains","remove","contains","add","remove","add","add","remove","remove","add","contains","contains","add","add","contains","add","add","remove","add","add","add","add","add","contains","add","contains","contains","contains","add","remove","contains","add","add","remove","remove","add","remove","contains","contains","add","remove","add","remove","add","add","add","add","add","contains","add","add","add","add","add","add","add","add","remove","add","add","add","add","remove","add","add","add","add","contains","remove","add","remove","add","add","remove","add","remove","add","add","add","add","add","contains","contains","contains","add","remove","add","contains","add","add","remove","remove","add","contains","add","add","contains","contains","add","remove","add","add","add","add","add","remove","add","add","remove","add","contains","add","remove","add","add","contains","add","contains","add","contains","add","add","add","add","add","add","add","add","add","add","contains","remove","contains","contains","remove","contains","contains","add","add","contains","contains","contains","contains","contains","add","add","contains","add","add","contains","add","add","add","add","contains","add","contains","add","contains","remove","remove","add","remove","add","add","add","add","remove","add","contains","add","add","add","remove","add","add","add","contains","add","add","remove","add","contains","add","add","remove","add","contains","add","add","add","add","add","add","contains","add","contains","contains","contains","add","contains","contains","add","add","add","contains","contains","add","remove","add","add","remove","add","add","add","contains","add","add","contains","contains","add","add","add","remove","add","remove","add","add","add","remove","remove","add","add","remove","remove","add","add","remove","remove","contains","remove","add","add","add","contains","contains","remove","remove","add","add","add","add","add","add","remove","add","contains","add","contains","contains","add","add","remove","add","remove","add","contains","contains","contains","remove","remove","add","add","remove","add","add","add","add","add","add","add","remove","add","contains","add","add","add","add","add","contains","remove","contains","remove","remove","contains","add","add","contains","remove","add","add","contains","add","contains","remove","add","add","add","contains","remove","add","contains","add","add","contains","remove","add","remove","add","add","add","add","add","add","add","remove","remove","contains","add","add","add","contains","add","add","add","add","add","add","add","contains","add","remove","add","add","remove","add","add","contains","contains","contains","add","add","add","remove","add","remove","add","remove","remove","add","add","remove","remove","contains","contains","contains","remove","add","add","add","add","contains","add","remove","contains","add","add","add","remove","contains","add","contains","contains","add","add","remove","add","remove","add","add","add","remove","remove","add","contains","add","contains","contains","remove","add","add","add","contains","add","add","add","add","add","add","add","add","add","add","add","add","add","add","remove","contains","add","add","add","add","remove","add","contains","add","contains","remove","add","add","add","remove","add","contains","remove","add","contains","contains","remove","add","contains","add","contains","add","remove","add","contains","add","contains","add","contains","contains","add","remove","contains","remove","add","add","add","add","add","add","contains","contains","add","add","add","add","add","add","contains","remove","add","add","add","add","add","add","add","remove","add","add","remove","add","contains","add","add","remove","remove","add","remove","remove","contains","remove","add","remove","add","add","remove","add","add","remove","add","add","add","add","add","add","add","add","add","add","contains","contains","add","remove","remove","add","add","remove","remove","contains","add","contains","remove","add","add","remove","add","contains","add","remove","add","add","add","add","add","add","remove","remove","contains","add","remove","add","add","remove","contains","add","add","add","contains","contains","add","add","add","add","remove","add","contains","add","add","add","add","remove","remove","remove","contains","contains","add","add","remove","remove","contains","add","remove","add","add","contains","contains","remove","add","remove","contains","remove","remove","add","add","remove","add","add","remove","add","add","add","remove","remove","remove","add","contains","remove","add","add","add","add","add","add","remove","remove","add","add","add","remove","add","add","remove","add","add","add","add","add","contains","add","add","remove","add","remove","add","remove","contains","add","add","contains","remove","add","add","remove","add","contains","remove","add","add","add","remove","contains","add","add","remove","contains","add","add","add","contains","add","add","remove","add","remove","add","add","add","contains","remove","contains","add","add","remove","add","remove","add","remove","contains","add","remove","add","remove","add","add","add","add","remove","add","contains","add","add","add","add","remove","remove","contains","remove","add","add","remove","add","add","contains","contains","remove","remove","add","add","add","contains","remove","add","contains","add","add","add","add","add","add","add","add","add","contains","add","add","add","add","add","add","remove","contains","contains","contains","add","add","add","add","add","contains","add","add","add","remove","add","add","add","add","add","add","add","remove","add","contains","contains","add","remove","add","add","contains","contains","remove","remove","contains","contains","add","remove","add","add","contains","add","contains","contains","remove","contains","add","add","add","contains","contains","add","add","add","add","remove","add","add","remove","remove","remove","add","add","add","contains","add","add","remove","add","add","remove","add","contains","add","remove","remove","contains","contains","add","add","contains","add","remove","add","add","contains","remove","add","add","add","add","add","add","remove","add","add","add","remove","add","add","add","remove","remove","add","add","add","add","remove","add","contains","add","remove","add","add","contains","add","contains","contains","add","remove","remove","contains","remove","add","remove","remove","add","add","add","contains","add","contains","add","add","remove","contains","remove","add","add","add","contains","add","remove","contains","add","contains","contains","contains","add","add","contains","add","add","contains","add","add","add","add","add","add","add","add","add","add","add","add","add","add","add","remove","add","contains","add","add","add","contains","contains","add","add","add","contains","add","add","add","add","remove","add","contains","add","add","add","add","contains","contains","contains","contains","add","add","contains"};
        int[] inputValues = {73,874,922,582,156,674,361,802,346,512,45,731,707,830,874,634,45,2,412,651,781,376,414,870,886,169,69,169,680,997,903,639,209,83,346,109,680,121,575,823,724,663,320,434,812,889,576,474,880,45,871,502,790,436,723,476,998,116,561,140,163,870,202,911,371,422,40,97,250,664,166,344,110,438,130,326,922,51,383,458,211,140,881,8,493,197,334,580,976,812,197,696,285,797,507,841,853,892,471,823,590,997,512,588,285,790,509,458,93,194,161,146,683,953,409,806,390,841,464,273,32,940,486,311,40,949,584,57,874,768,905,738,916,463,275,346,911,593,227,717,627,461,921,9,100,703,883,68,120,635,589,95,252,349,898,64,658,373,760,99,60,227,69,345,432,860,146,357,590,909,855,974,951,802,321,502,916,843,801,535,458,594,204,623,394,397,791,955,30,532,513,69,286,397,161,376,905,132,699,160,378,228,61,924,439,273,72,410,578,124,170,302,512,838,125,72,568,107,228,425,11,938,51,928,915,320,237,464,3,636,299,326,518,634,946,969,768,223,923,151,110,986,471,983,266,225,211,968,724,662,282,374,224,377,714,500,593,15,506,149,390,169,62,434,952,172,311,587,881,255,688,146,976,234,746,202,7,506,585,409,545,706,814,326,591,642,761,385,520,428,35,967,767,652,121,936,958,49,760,145,235,659,801,845,867,348,386,550,271,171,455,538,783,975,674,449,636,729,714,462,732,627,588,69,587,540,204,114,153,668,105,929,895,300,121,583,922,95,29,677,316,822,366,69,58,930,498,977,904,12,33,458,530,927,916,516,577,846,220,705,439,794,172,653,190,842,251,899,959,569,120,848,472,760,328,34,974,648,907,284,900,386,293,391,177,521,356,845,695,654,166,561,41,20,801,619,727,18,352,286,381,979,173,702,135,475,476,296,930,185,282,822,992,351,235,765,732,293,649,566,234,535,787,749,660,438,696,861,190,165,207,931,425,357,302,158,754,70,164,152,414,592,325,609,870,327,723,855,580,3,668,484,493,706,35,393,464,815,652,830,654,550,870,14,30,395,931,457,525,474,438,135,95,520,930,516,175,641,829,672,28,788,919,657,286,873,824,58,140,857,36,140,663,961,481,895,795,516,243,593,957,914,545,749,3,158,314,790,596,36,914,717,242,929,553,591,992,163,29,784,69,789,705,641,390,544,212,641,455,112,970,434,144,474,261,451,912,22,231,430,456,752,413,957,860,816,813,540,150,974,128,106,943,407,14,386,454,219,610,764,586,953,722,956,914,705,4,311,260,938,674,194,97,964,639,997,428,264,350,947,36,31,948,975,597,703,473,131,554,299,693,645,947,143,700,236,77,629,414,426,680,273,416,9,571,827,838,169,111,62,655,500,353,924,295,661,707,231,415,692,392,2,907,906,350,59,975,531,771,315,476,97,394,306,215,473,661,915,949,522,320,404,361,221,318,843,641,255,595,737,9,772,771,896,180,696,549,51,979,403,319,252,469,25,936,249,236,885,127,712,791,51,466,413,672,745,353,358,742,9,417,38,591,332,670,429,57,952,174,292,55,23,31,112,247,414,849,190,37,827,714,8,380,874,918,849,484,522,286,655,324,876,346,582,856,772,989,997,928,692,907,419,332,967,802,161,9,827,157,774,529,703,289,813,643,373,823,876,354,108,669,406,521,634,388,717,463,942,221,224,802,116,45,268,520,995,49,67,525,381,792,351,246,810,675,967,866,871,234,794,479,832,604,860,791,818,943,167,798,71,402,939,299,916,494,812,440,421,228,946,418,493,414,72,78,112,464,913,680,250,373,120,432,842,352,145,93,862,617,600,90,979,997,4,492,178,85,476,67,458,284,939,62,381,11,378,947,623,156,114,732,93,995,145,313,827,731,516,914,161,508,870,10,111,288,914,342,490,970,319,764,182,957,173,942,417,828,481,630,322,170,655,121,181,739,350,180,569,283,81,1,644,519,920,487,550,175,217,374,96,851,777,792,49,371,167,97,571,371,221,398,510,280,379,746,872,988,984,689,650,957,846,854,81,856,951,129,44,897,494,577,143,44,278,619,370,820,514,936,373,712,356,677,502,949,926,236,897,731,24,521,826,20,790,864,770,589,739,728,692,99,823,563,702,24,864,899,320,827,246,996,63,398,636,342,570,654,409,126,216,4,277,87,177,922,675,644,447,899,937,870,283,561,916,336,595,72,808,718,64,183,44,150,339,607,203,646,717,343,518,166,255,290,411,350,16,215,96,170,438};
        Boolean[] expected = {null,null,false,null,null,null,null,null,null,null,null,false,false,null,true,null,true,false,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,true,false,true,null,null,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,false,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,false,null,true,null,null,null,null,null,null,null,true,true,null,null,false,null,null,null,null,null,null,null,null,true,null,true,true,false,null,null,false,null,null,null,null,null,null,false,true,null,null,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,false,true,true,null,null,null,true,null,null,null,null,null,false,null,null,true,true,null,null,null,null,null,null,null,null,null,null,null,null,false,null,null,null,null,true,null,true,null,false,null,null,null,null,null,null,null,null,null,null,false,null,false,true,null,false,true,null,null,true,false,false,false,true,null,null,true,null,null,false,null,null,null,null,true,null,false,null,false,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,true,null,null,null,null,true,null,null,null,null,true,null,null,null,null,null,null,false,null,false,false,true,null,true,false,null,null,null,false,false,null,null,null,null,null,null,null,null,true,null,null,false,true,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,false,true,null,null,null,null,null,null,null,null,null,null,false,null,true,false,null,null,null,null,null,null,false,false,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,false,null,true,null,null,true,null,null,true,null,null,null,false,null,false,null,null,null,null,true,null,null,true,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,true,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,true,false,true,null,null,null,null,null,null,null,null,null,null,null,null,null,false,false,true,null,null,null,null,null,true,null,null,true,null,null,null,null,true,null,true,true,null,null,null,null,null,null,null,null,null,null,null,true,null,true,false,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,true,null,false,null,null,null,null,null,null,true,null,null,true,true,null,null,false,null,true,null,null,null,false,null,true,null,false,true,null,null,false,null,null,null,null,null,null,null,false,true,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,false,null,null,null,null,null,null,null,true,null,true,null,null,null,null,null,true,null,null,null,null,null,null,null,null,null,null,false,null,null,null,null,null,true,null,null,null,true,true,null,null,null,null,null,null,true,null,null,null,null,null,null,null,true,true,null,null,null,null,true,null,null,null,null,true,true,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,true,null,null,false,null,null,null,null,null,false,null,null,null,null,null,true,null,null,null,true,null,null,null,true,null,null,null,null,null,null,null,null,false,null,true,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,false,null,null,null,null,null,null,false,true,null,null,null,null,null,true,null,null,true,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,true,true,true,null,null,null,null,null,true,null,null,null,null,null,null,null,null,null,null,null,null,null,true,true,null,null,null,null,true,true,null,null,true,false,null,null,null,null,true,null,true,false,null,false,null,null,null,false,false,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,null,null,null,false,null,null,null,false,true,null,null,false,null,null,null,null,true,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,null,false,null,false,false,null,null,null,true,null,null,null,null,null,null,null,true,null,false,null,null,null,true,null,null,null,null,false,null,null,true,null,true,true,true,null,null,false,null,null,false,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,true,null,null,null,true,false,null,null,null,false,null,null,null,null,null,null,false,null,null,null,null,false,true,false,true,null,null,false};
        Boolean[] result = new Boolean[expected.length];

        for(int i = 0; i < inputCommands.length; i++) {
            switch(inputCommands[i]) {
                case "add" -> {
                    myHashSet.add(inputValues[i]);
                    result[i] = null;
                }
                case "contains" -> {
                    result[i] = myHashSet.contains(inputValues[i]);
                }
                case "remove" -> {
                    myHashSet.remove(inputValues[i]);
                    result[i] = null;
                }
            }
        }

        Assertions.assertArrayEquals(expected, result);
    }
}
