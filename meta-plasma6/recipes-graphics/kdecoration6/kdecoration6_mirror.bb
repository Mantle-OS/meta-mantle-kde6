SUMMARY = "Window decoration framework for KDE Plasma"
DESCRIPTION = "KDecoration provides a plugin-based C++ library for \
implementing and managing window decorations in KDE Plasma. It defines \
interfaces for decoration themes, window borders, title bars, control \
buttons and their interaction with the window manager. The framework \
separates decoration rendering and configuration from the compositor \
backend, allowing independently developed decoration plugins."

HOMEPAGE = "https://invent.kde.org/plasma/kdecoration"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-2.1-only"

inherit plasma6
