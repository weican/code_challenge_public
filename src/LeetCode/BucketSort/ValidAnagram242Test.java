package LeetCode.BucketSort;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class ValidAnagram242Test {

    @Test
    public void isAnagram() {

        ValidAnagram242 validAnagram242 = new ValidAnagram242();

        Assert.assertEquals(false, validAnagram242.isAnagram("a","b"));
        Assert.assertEquals(true, validAnagram242.isAnagram("dad","add"));
        Assert.assertEquals(false, validAnagram242.isAnagram("kittyapple","apple"));
        Assert.assertEquals(false, validAnagram242.isAnagram("","apple"));
    }
}