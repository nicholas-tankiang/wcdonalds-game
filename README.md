# wcdonalds-game

A simple Java Swing horror game. The player fills food orders on a kitchen display system while customers talk in a visual-novel style text box. Orders grow over time, and strange things happen as the game progresses or orders fail.

CLASSES

Customer
- Holds a customer type (enum CustomerType) and the requested order
  (List<ItemOrder>)
- Provides getters for type and order, and an image path based on type
- Does not store dialogue, run timers, check orders or draw anything

ItemOrder (planned)
- Represents one line of an order: a menu item and its quantity
  (e.g. 2 x Coke); a full order is a List<ItemOrder>
- Used for both the customer's requested order and the player's
  submitted order
- Compares two orders regardless of the sequence items were added
- Does not need a superclass, item subclasses or prices
- Undecided: item name as a String or a FoodItem enum

DialogueHandler (planned, skeleton drafted)
- Builds intro, order, success and failure lines based on customer type
- Reads from text files, one per customer type and line type
  (e.g. dialogue/normal-intro.txt), with one possible line per row
- Picks a row at random
- Replaces {order} with item quantities and names
- Tracks the visit stage (intro, order, outro) so the UI knows what a
  click on the text box should do
- Returns text only; does not draw, run timers or check orders