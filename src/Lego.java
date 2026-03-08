public class Lego {


    static int amountOfBricks = 75;
    static int containerCapacity = 8;

    static int fullContainers;
    static int totalContainers;
    static int blocksLeft;

    public static void main(String[] args) {

        System.out.println("Number of Lego bricks available: " + amountOfBricks);
        System.out.println("Each container can hold: " + containerCapacity + " blocks");


        fullContainers = amountOfBricks / containerCapacity;
        System.out.println("Full containers that can be filled: " + fullContainers);


        blocksLeft = amountOfBricks % containerCapacity;
        System.out.println("Blocks remaining after filling full containers: " + blocksLeft);


        if (blocksLeft > 0) {
            totalContainers = fullContainers + 1;
        } else {
            totalContainers = fullContainers;
        }

        System.out.println("Total number of containers needed (including partially filled): " + totalContainers);


        if (blocksLeft > 0) {
            System.out.println("The last container is not completely full and contains " + blocksLeft + " blocks.");
        } else {
            System.out.println("All containers are completely full.");
        }

    }
}
