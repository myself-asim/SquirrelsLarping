package gui.components;
import java.awt.Color;

public final class MyThemes {// Main Backgrounds
    public static final Color SIDEBAR_LEFT_BACKGROUND    = new Color(0x0A, 0x0F, 0x14); // #0A0F14 - Far-left server bar
    public static final Color CHANNEL_LIST_BACKGROUND    = new Color(0x10, 0x18, 0x20); // #101820 - Channel sidebar
    public static final Color CHAT_BACKGROUND            = new Color(0x15, 0x20, 0x2B); // #15202B - Main chat area
    public static final Color LOGIN_PAGE_BACKGROUND      = new Color(0x0A, 0x0F, 0x14); // #0A0F14 - Outer login screen
    public static final Color LOGIN_CARD_BACKGROUND      = new Color(0x15, 0x20, 0x2B); // #15202B - Centered login box

    // Hover, Cards & Borders
    public static final Color HOVER_BACKGROUND           = new Color(0x1E, 0x2D, 0x3C); // #1E2D3C - Hovering over messages/channels
    public static final Color POPUP_BACKGROUND           = new Color(0x1E, 0x2D, 0x3C); // #1E2D3C - Dropdowns, tooltips, modals
    public static final Color DIVIDER_LINE               = new Color(0x27, 0x3A, 0x4D); // #273A4D - Lines between panels

    // Input Fields (Chat Box, Login Email/Password, Search)
    public static final Color INPUT_FIELD_BACKGROUND     = new Color(0x0E, 0x15, 0x1C); // #0E151C - Text box background
    public static final Color INPUT_FIELD_BORDER         = new Color(0x2D, 0x43, 0x57); // #2D4357 - Normal border
    public static final Color INPUT_FIELD_ACTIVE_BORDER  = new Color(0x64, 0xC4, 0xB8); // #64C4B8 - Border when typing
    public static final Color INPUT_PLACEHOLDER_TEXT     = new Color(0x83, 0x98, 0xA8); // #8398A8 - Hint text ("Type a message...")

    // Buttons & Links
    public static final Color PRIMARY_BUTTON             = new Color(0x64, 0xC4, 0xB8); // #64C4B8 - Send, Log In, Save buttons
    public static final Color PRIMARY_BUTTON_HOVER       = new Color(0x4E, 0xAB, 0x9F); // #4EAB9F - Button when hovered
    public static final Color PRIMARY_BUTTON_TEXT        = new Color(0x0A, 0x14, 0x18); // #0A1418 - Dark text inside main buttons
    public static final Color SECONDARY_BUTTON           = new Color(0x1E, 0x2D, 0x3C); // #1E2D3C - Cancel / Settings buttons
    public static final Color SECONDARY_BUTTON_HOVER     = new Color(0x27, 0x3A, 0x4D); // #273A4D - Secondary button hover
    public static final Color LINK_TEXT                  = new Color(0x64, 0xC4, 0xB8); // #64C4B8 - Clickable links

    // Text Colors
    public static final Color MAIN_TEXT                  = new Color(0xEA, 0xF1, 0xF5); // #EAF1F5 - Chat messages & titles
    public static final Color SECONDARY_TEXT             = new Color(0x83, 0x98, 0xA8); // #8398A8 - Timestamps & descriptions
    public static final Color MENTION_HIGHLIGHT          = new Color(0x64, 0xC4, 0xB8, 36); // Soft glow behind @mentions

    // User Status & Alerts
    public static final Color ONLINE_DOT                 = new Color(0x22, 0xC5, 0x5E); // #22C55E - Green online circle
    public static final Color IDLE_DOT                   = new Color(0xEA, 0xB3, 0x08); // #EAB308 - Yellow away circle
    public static final Color DO_NOT_DISTURB_DOT         = new Color(0xEF, 0x44, 0x44); // #EF4444 - Red busy circle
    public static final Color OFFLINE_DOT                = new Color(0x64, 0x74, 0x8B); // #64748B - Gray offline circle
    public static final Color ERROR_TEXT                 = new Color(0xEF, 0x44, 0x44); // #EF4444 - Wrong password / error text
    public static final Color ERROR_BOX_BACKGROUND       = new Color(0xEF, 0x44, 0x44, 28); // Red-tinted error banner
}