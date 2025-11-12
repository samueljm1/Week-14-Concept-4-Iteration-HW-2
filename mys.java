public class mys{

    public int mysFunction(String passage, String word){
        int index = 0;
        int count = 0;
        while(index <= passage.length() - word.length()){
            if(passage.substring(index, index + word.length()).equals(word)){
                count++;
            }
            index++;
        }
        return count;
    }


}