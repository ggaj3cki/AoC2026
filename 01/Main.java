import java.io.IOException;
import java.util.HashMap;

long oldFirstSolution(String[] arrOfNums) {
    HashMap<Integer, Integer> dict = new HashMap<Integer, Integer>();
    Integer[] tempArr = new Integer[]{0,0,0};
    Integer tempNum;
    for(String num : arrOfNums){
        tempNum = Integer.parseInt(num);
        if(dict.containsKey(tempNum)) {
            dict.put(tempNum, dict.get(tempNum) + 1);
        } else {
            dict.put(tempNum, 1);
        }
        if((!dict.containsKey(tempArr[0]) || (dict.get(tempNum)>dict.get(tempArr[0]))) && !tempNum.equals(tempArr[1]) && !tempNum.equals(tempArr[2])){
           tempArr[0] = tempNum;
        } else if((!dict.containsKey(tempArr[1]) || (dict.get(tempNum)>dict.get(tempArr[1]))) && !tempNum.equals(tempArr[0]) && !tempNum.equals(tempArr[2])) {
            tempArr[1] = tempNum;
        } else if((!dict.containsKey(tempArr[2]) || (dict.get(tempNum)>dict.get(tempArr[2]))) && !tempNum.equals(tempArr[0]) && !tempNum.equals(tempArr[1])) {
            tempArr[2] = tempNum;
        }
    }
    return tempArr[0]*tempArr[1]*tempArr[2];
}

long firstSolution(String[] arrOfNums) {
    HashMap<Integer, Integer> dict = new HashMap<Integer, Integer>();
    Integer[] tempArr = new Integer[]{0,0,0};
    Integer tempNum;
    for(String num : arrOfNums){
        tempNum = Integer.parseInt(num);
        if(dict.containsKey(tempNum)) {
            dict.put(tempNum, dict.get(tempNum) + 1);
        } else {
            dict.put(tempNum, 1);
        }
    }
    for(int i = 0; i < 3; ++i) {
        for(Map.Entry<Integer, Integer> entry : dict.entrySet()) {
            if(!dict.containsKey(tempArr[i]) || (entry.getValue()>dict.get(tempArr[i]))) {
                tempArr[i] = entry.getKey();
            }
        }
        dict.remove(tempArr[i]);
    }
    return (long) tempArr[0]*tempArr[1]*tempArr[2];
}

long secondSolution(String[] arrOfNums) {
    HashMap<Integer, Integer> dict = new HashMap<Integer, Integer>();
    Integer[] tempArr = new Integer[]{0,0,0};
    Integer tempNum;
    for(String num : arrOfNums){
        tempNum = Integer.parseInt(num);
        if(dict.containsKey(tempNum)) {
            dict.put(tempNum, dict.get(tempNum) + 1);
        } else {
            dict.put(tempNum, 1);
        }
    }
    for(int i = 0; i < 3; ++i) {
        for(Map.Entry<Integer, Integer> entry : dict.entrySet()) {
            if(!dict.containsKey(tempArr[i]) || (entry.getValue()<dict.get(tempArr[i]))) {
                tempArr[i] = entry.getKey();
            }
        }
        dict.remove(tempArr[i]);
    }

    return (long) tempArr[0]*tempArr[1]*tempArr[2];
}

void main(String[] args) throws IOException {
    if (args.length <= 0) {
        System.err.println("File path not provided");
        System.exit(1);
    }
    var filepath = args[0];
    String[] inputFile = Files.readAllLines(Path.of(filepath)).toArray(new String[0]);
    IO.println(firstSolution(inputFile));
    IO.println(secondSolution(inputFile));

}