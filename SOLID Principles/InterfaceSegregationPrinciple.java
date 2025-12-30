/**
 * Interface Segregation Principle (ISP)
 * Don't force clients to depend on methods they don't use.
 */

// ❌ Bad: Fat interface
interface Worker {
    void work();

    void eat();

    void sleep();
}

class Human implements Worker {
    public void work() {
    }

    public void eat() {
    }

    public void sleep() {
    }
}

class Robot implements Worker {
    public void work() {
    }

    public void eat() {
    } // Robot doesn't eat!

    public void sleep() {
    } // Robot doesn't sleep!
}

// ✅ Good: Segregated interfaces
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

class Human implements Workable, Eatable, Sleepable {
    public void work() {
    }

    public void eat() {
    }

    public void sleep() {
    }
}

class Robot implements Workable {
    public void work() {
    }
}

public class InterfaceSegregationPrinciple {
    public static void main(String[] args) {
        Human human = new Human();
        Robot robot = new Robot();

        human.work();
        human.eat();
        human.sleep();

        robot.work();
        // Robot only implements what it needs
    }
}