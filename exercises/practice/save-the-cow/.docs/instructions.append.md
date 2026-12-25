# Instructions append

## Hints

One main aspect of Functional Programming is to have [side-effect][side-effect] free functions, not to have to wonder that hidden objects a function has changed.

With [Reactive Programming][reactive-programming], instead of having a component actively looking for work, this work is pushed to the component.
This is similar to callbacks, but at a much higher level, with more powerful abstractions.
Very often, Reactive Programming is used in conjunction with Functional programming.

In the exercise, we will be using [RxJava][rxjava], a well-known library for Reactive Programming with a Java API.

The simulated context of this exercise is an application receiving two inputs:

- the word to guess,
- the letters guessed by the player.

The letters guessed by the player is an [`Observable`][observable-docs] that emits the letters guessed.
You can subscribe to this `Observable` to "react" to the letters guessed by the player.
For example, the game engine pushes new letter inputs when the player chooses a letter.
Many Reactive Frameworks offer powerful abstractions, such as [`map`][map-docs] that allows you to change the received input, or [`merge`][merge-docs] that lets you merge together one or more `Observable`s.

The class `State` represents the state of the game, at a point in time.
The return is an `Observable` of `State`, allowing a front-end to display the state of the game.
In this exercise, you have to find a way to use both inputs to generate this output.

[side-effect]: https://en.wikipedia.org/wiki/Side_effect_(computer_science)
[reactive-programming]: https://en.wikipedia.org/wiki/Reactive_programming
[rxjava]: https://github.com/reactivex/rxjava
[observable-docs]: https://reactivex.io/RxJava/3.x/javadoc/io/reactivex/rxjava3/core/Observable.html
[map-docs]: https://reactivex.io/documentation/operators/map.html
[merge-docs]: https://reactivex.io/documentation/operators/merge.html
