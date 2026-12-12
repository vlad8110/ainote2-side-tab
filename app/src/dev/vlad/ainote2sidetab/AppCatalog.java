package dev.vlad.ainote2sidetab;
import java.util.*;
import java.util.function.Predicate;
final class AppCatalog {
 static final class Entry {final String label,pkg;Entry(String label,String pkg){this.label=label;this.pkg=pkg;}}
 static boolean move(List<Entry> apps,String source,String target){
  int from=-1,to=-1;for(int i=0;i<apps.size();i++){if(apps.get(i).pkg.equals(source))from=i;if(apps.get(i).pkg.equals(target))to=i;}
  if(from<0||to<0||from==to)return false;Entry moving=apps.remove(from);apps.add(to,moving);return true;
 }
 static List<Entry> available(List<Entry> choices,Predicate<String> launchable){List<Entry> available=new ArrayList<>();for(Entry entry:choices)if(launchable.test(entry.pkg))available.add(entry);return available;}
}
