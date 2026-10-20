package notes.design_patterns.book_head_first.`01_intro_to_design_patterns`.duck

fun main() {
    val mallardDuck = MallardDuck(FlyWithWings(), Quack())
    mallardDuck.performQuack()
    mallardDuck.performFly()

    val modelDuck = ModelDuck(flyBehavior = FlyNoWay(), quackBehavior = Quack())
    modelDuck.performFly()
    modelDuck.updateFlyBehavior(flyBehavior = FlyRocketPowered())
    modelDuck.performFly()

    modelDuck.performQuack()
    modelDuck.updateQuackBehavior(quackBehavior = Squeak())
    modelDuck.performQuack()
}
