package notes.design_patterns.book_head_first.`01_intro_to_design_patterns`.duck

class ModelDuck(
    override var flyBehavior: FlyBehavior,
    override var quackBehavior: QuackBehavior
) : Duck() {
    override fun display() {
        println("I am a model duck")
    }
}
