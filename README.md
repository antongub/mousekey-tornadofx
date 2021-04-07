# mousekey
MouseKey is a desktop tool which helps you in your everyday digital work life.  
The "Key" (hehe) of this is to track the mouse activity and trigger linked actions to it.

## Canceled!
I am sorry to announce, but I am going to cancel this Project. At least in this Technology Setup.  
I often came back to this Project and wanted to add Features, but I encountered everytime multiple obstacles.  
Which is completely normal as a Developer, but some Obstacles needed either a "too much effort"- fix or were hard to
cross for a Desktop Development Newbie.

### Used Technology
So firstly let me say, why I decided to use these Frameworks and Programming Languages.  
But I am not that conscious of the handling with these technologies and did this project to also learn these
technologies.

- Java:  
  I decided to use Java because I can compile the Project on one Operating System and use the Application on multiple
  Operating Systems (Linux, Mac, Windows).
- JavaFx:  
  This is the "newer" Version of Java AWT which is a widely used Java desktop Framework. I chose this Framework also,
  because it has more native functionality like other frameworks.
- Kotlin:  
  Kotlin is semantic sugar. There is no reason to not use it. It is a programming language which has multiple nice
  Features and can be used simultaneously in relation to Java.
- TornadoFx:  
  TornadoFx is a JavaFX Framework for Kotlin and I like the way and manner how readable the code can look like.

### Reason
There are multiple Reasons why I canceled this Project. But the main Reason is the support for Tray Icons.  
FYI: I am using Linux as an Operating System and Ubuntu 18.04 as my Distribution and gnome3 as my Desktop environment

- Support for Tray Icons  
  Since the beginning of this Project I had very clear in my mind that I want the application be accessible through a
  Tray Icon and handle multiple actions via these. So that's why I wanted to implement this early.  
  Sounds easy to implement, but I encountered one pretty harsh error: `System Tray is not supported on your System`. The
  Reason why I got this error is that since a specific Ubuntu version, they removed Tray Icons.  
  But yes, there are solutions for this: Install a gnome extension and a System library. But I was confused, why do I
  have to add a library? I got some applications on my System which appear as a Tray Icon. So I have to install a gnome
  extension (where the Installation failed without a message), and a library which I currently do not know how to
  implement. And this just, so I can implement System Tray Icons in my Application on my System. And these Tray Icons
  won't appear on any other Ubuntu (18.04+) System unless they do the same? So it's a big deal for me. I know, it's "
  just" the Tray Icon. But this Application depends heavily on them.  
  `Conclusion`: I can only use tray icons if I install multiple dependencies, which potential Users needs to install
  too.
- JavaFx and Tray Icons  
  By the way, all the error tracking was quite difficult because System Tray Icons are not implemented in JavaFx. Not a
  big deal, because Java AWT supports these, and you can just use their library. But you have to implement relatively
  much Java AWT code for a JavaFX Application.
- JavaFx and JDK  
  Oh boy. I hardly remember but this was so annoying.  
  So since a specific JDK version, they removed the JavaFX library of it. If you use Java 1.8 it should work, but I
  wanted to use a newer version.  
  So you have to go through a lot of research and torture to finally find a way that it works.  
  I need to admit that I am not that familiar with Java and the solution looking back always seems easy.  
  Btw. I ended up just installing a specific java version via sdkmanager. But until I reached this Information it cost
  me lots of time.
- Inexperienced and Hard to find Resources  
  Like I often said in here, I am not that familiar with Java and in general Desktop Development frameworks like Java
  AWT and JavaFx. And because that is not enough, I used a Framework (Tornadofx) which is not as widely used as it
  should be. So researching error solutions was quite hard because I have to dig through tornadofx, javafx, java awt,
  kotlin and java resources. But this is actually not a real reason, because this often appears when you begin with
  something new. You don't know where to start and research.
- Exhaustion and no fun   
  So multiple Error Messages, being unknowingly, expended futile effort, ... these all led to the situation that I had
  no more fun doing this project.

## Conclusion
After a lot of frustration-rich moments, I decided to cancel this project. This project consumed too much time for "
easy" tasks (e.g. setup). I couldn't concentrate on the implementation of the Features, because I had to deal with
several other stuff first. I am still going to implement the Idea but with other technology in hope I can focus more on
development.
