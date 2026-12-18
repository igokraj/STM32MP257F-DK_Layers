#!/bin/sh
# Restart Weston when HDMI state changes:  disconnected -> connected
sleep 2
STATE_FILE=/run/hdmi-last-state
NEW=$(cat /sys/class/drm/card*-HDMI-A-1/status 2>/dev/null)
OLD=$(cat "$STATE_FILE" 2>/dev/null || echo disconnected)
echo "$NEW" > "$STATE_FILE"

if [ "$NEW" = "connected" ] && [ "$OLD" != "connected" ]; then
    logger "hdmi-hotplug: HDMI connected -> restart Weston"
    systemctl restart weston-graphical-session
fi
