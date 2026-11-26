
package org.example;

public class Manager extends Employee implements Workable {

    private int teamSize;

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }

    @Override
    public void performDuties() {
        System.out.println("Manager is managing the team.");
    }
}
