package notes.design_patterns.book_head_first.`01_intro_to_design_patterns`.duck

class FlyRocketPowered: FlyBehavior {
    override fun fly() {
        println("I am flying with a rocket!")
    }
}
