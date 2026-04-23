package com.project;

// pyramid class, that corresponds to the information in the json file
public class Pyramid {

  protected Integer id;
  protected String name;
  protected String[] contributors;

  // constructor
  public Pyramid(
      Integer pyramidId,
      String pyramidName,
      String[] pyramidContributors) {
    id = pyramidId;
    name = pyramidName;
    contributors = pyramidContributors;
  }

  // print pyramid
  public void print() {
    System.out.printf("Pyramid %s\n", name);
    System.out.printf("id: %s\n", id);
    for (int i = 0; i < contributors.length; i++) {
      int idx = i + 1;
      System.out.printf("Contributor %d %s:\n", idx, contributors[i]);
    }
  }
}
