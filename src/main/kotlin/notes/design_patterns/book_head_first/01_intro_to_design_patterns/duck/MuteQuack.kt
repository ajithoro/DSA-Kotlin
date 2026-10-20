package notes.design_patterns.book_head_first.`01_intro_to_design_patterns`.duck

class MuteQuack: QuackBehavior {
    override fun quack() {
        println("<<Silence>>")
    }
}
