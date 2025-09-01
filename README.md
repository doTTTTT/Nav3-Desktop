Sample project for crash on destkop with nav3 (1.0.0-alpha08):

`No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner`

Issue is that nav3 use it's own `LocalNavigationEventDispatcherOwner`, instead of the `LocalNavigationEventDispatcherOwner` from navigationevent. That prevent use from providing our own `NavigationEventDispatcherOwner`.
