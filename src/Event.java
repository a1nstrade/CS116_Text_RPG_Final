import java.util.Random;

public class Event {
    private final String name;
    private final String description;
    private final Npc npc;

    public Event(String name, String description, Npc npc) {
        this.name = name;
        this.description = description;
        this.npc = npc;
    }

    public void happens(Player player, GameInput input, Random random) {
        System.out.println("\nRoom event: " + name);
        System.out.println(description);
        // let the npc decide what happens in this room
        npc.interact(player, input, random);
    }
}
