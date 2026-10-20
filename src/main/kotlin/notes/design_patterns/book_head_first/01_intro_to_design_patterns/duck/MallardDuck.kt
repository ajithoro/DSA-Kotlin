package notes.design_patterns.book_head_first.`01_intro_to_design_patterns`.duck

class MallardDuck(
    override var flyBehavior: FlyBehavior,
    override var quackBehavior: QuackBehavior,
) : Duck() {
    override fun display() {
        println("I'm a real Mallard duck")
    }
}
