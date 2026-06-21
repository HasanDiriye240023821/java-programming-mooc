
public class HealthStation {
    private int weighingNum;


    public int weigh(Person person) {
        // return the weight of the person passed as the parameter
        weighingNum++;
        return person.getWeight();
    }
    
    public void feed(Person person) {
        person.setWeight(person.getWeight() + 1);
    }
    
    public int weighings() {
        return weighingNum;
    }

}
