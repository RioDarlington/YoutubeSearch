package dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@AllArgsConstructor
@Getter


public class Input
{
    private String youtuber;
    private String amount;

    public static Input decode(Map<String, String> row)
    {
        return new Input
                (
                row.get("youtuber"),
                row.get("amount")
                );
    }
}