# Design explanation

**Why is this topic personal or humorous to you?**
I am interestd in politics so I made political parties

**What does each class represent and why does the primary class contain an object of the second class?**
Primary class represents a political party, secondary class represents a party leader, third class tests the first two classes. 
The primary class contains an object of the second class because a leader is part of the party
**What defaults does your no-argument constructor use, and why?**
It defaults to a Liberal center-right party led by me because a party like that would lead the world into a golden age not unlike
the world after meshiach
**What is the purpose of your third constructor? Which arguments does it accept?**
The third constructor is a partial constructor that represents a new party, so it doesn't have any elections won or lost or any reps,
but still has an ideology, name, polling average, and leader 
**How do you ensure the creation counter increases exactly once per object?**
By putting *creation counter*++ at the end of each constructor
**What does your tester demonstrate?**
All of my contructors and both classes functrion properly